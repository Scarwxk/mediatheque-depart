package fr.unilasalle.mediatheque.service;

import fr.unilasalle.mediatheque.modele.Document;
import fr.unilasalle.mediatheque.modele.Emprunt;
import fr.unilasalle.mediatheque.repository.DocumentRepository;
import fr.unilasalle.mediatheque.repository.EmpruntRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class DocumentService {

    private final DocumentRepository documentRepository;
    private final EmpruntRepository empruntRepository;

    public DocumentService(DocumentRepository documentRepository, EmpruntRepository empruntRepository) {
        this.documentRepository = documentRepository;
        this.empruntRepository = empruntRepository;
    }

    public List<Document> lister() {
        return documentRepository.findAll();
    }

    public Document trouver(Long id) {
        Optional<Document> document = documentRepository.findById(id);
        if (document.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Document introuvable");
        }
        return document.get();
    }

    // Règle métier : on ne peut pas emprunter un document déjà emprunté
    @Transactional // les deux enregistrements réussissent ensemble, ou aucun
    public Emprunt emprunter(Long id, String emprunteur) {
        Document document = trouver(id);
        if (!document.isDisponible()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Document déjà emprunté");
        }
        document.setDisponible(false);
        documentRepository.save(document);

        // Livre ou Film ? Java appelle la bonne version de dureeMaxEmprunt()
        LocalDate aujourdhui = LocalDate.now();
        LocalDate retourPrevu = aujourdhui.plusDays(document.dureeMaxEmprunt());
        Emprunt emprunt = new Emprunt(document, emprunteur, aujourdhui, retourPrevu);
        return empruntRepository.save(emprunt);
    }

    public Document retourner(Long id) {
        Document document = trouver(id);
        if (document.isDisponible()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ce document n'est pas emprunté");
        }
        document.setDisponible(true);
        return documentRepository.save(document);
    }
}
