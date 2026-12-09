package fr.unilasalle.mediatheque.service;

import fr.unilasalle.mediatheque.modele.Emprunt;
import fr.unilasalle.mediatheque.modele.Livre;
import fr.unilasalle.mediatheque.repository.EmpruntRepository;
import fr.unilasalle.mediatheque.repository.LivreRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class LivreService {

    private final LivreRepository livreRepository;
    private final EmpruntRepository empruntRepository;
    private final AuteurService auteurService;

    public LivreService(LivreRepository livreRepository, EmpruntRepository empruntRepository,
                        AuteurService auteurService) {
        this.livreRepository = livreRepository;
        this.empruntRepository = empruntRepository;
        this.auteurService = auteurService;
    }

    public List<Livre> lister() {
        return livreRepository.findAll();
    }

    public long compter() {
        return livreRepository.count();
    }

    public List<Livre> rechercher(String mot) {
        return livreRepository.findByTitreContainingIgnoreCase(mot);
    }

    public Livre trouver(Long id) {
        Optional<Livre> livre = livreRepository.findById(id);
        if (livre.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Livre introuvable");
        }
        return livre.get();
    }

    public Livre creer(Livre livre) {
        // Le JSON ne contient que l'id de l'auteur : on charge l'auteur complet
        livre.setAuteur(auteurService.trouver(livre.getAuteur().getId()));
        return livreRepository.save(livre);
    }

    public Livre modifier(Long id, Livre nouveau) {
        Livre livre = trouver(id);
        livre.setTitre(nouveau.getTitre());
        livre.setAuteur(auteurService.trouver(nouveau.getAuteur().getId()));
        livre.setAnnee(nouveau.getAnnee());
        return livreRepository.save(livre);
    }

    public void supprimer(Long id) {
        Livre livre = trouver(id);
        livreRepository.delete(livre);
    }

    // Règle métier : on ne peut pas emprunter un livre déjà emprunté
    @Transactional // les deux enregistrements réussissent ensemble, ou aucun
    public Emprunt emprunter(Long id, String emprunteur) {
        Livre livre = trouver(id);
        if (!livre.isDisponible()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Livre déjà emprunté");
        }
        livre.setDisponible(false);
        livreRepository.save(livre);

        LocalDate aujourdhui = LocalDate.now();
        Emprunt emprunt = new Emprunt(livre, emprunteur, aujourdhui, aujourdhui.plusDays(21));
        return empruntRepository.save(emprunt);
    }

    public Livre retourner(Long id) {
        Livre livre = trouver(id);
        if (livre.isDisponible()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ce livre n'est pas emprunté");
        }
        livre.setDisponible(true);
        return livreRepository.save(livre);
    }
}
