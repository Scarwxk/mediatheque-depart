package fr.unilasalle.mediatheque.service;

import fr.unilasalle.mediatheque.modele.Livre;
import fr.unilasalle.mediatheque.repository.LivreRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class LivreService {

    private final LivreRepository livreRepository;

    public LivreService(LivreRepository livreRepository) {
        this.livreRepository = livreRepository;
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
        return livreRepository.save(livre);
    }

    public Livre modifier(Long id, Livre nouveau) {
        Livre livre = trouver(id);
        livre.setTitre(nouveau.getTitre());
        livre.setAuteur(nouveau.getAuteur());
        livre.setAnnee(nouveau.getAnnee());
        return livreRepository.save(livre);
    }

    public void supprimer(Long id) {
        Livre livre = trouver(id);
        livreRepository.delete(livre);
    }

    // Règle métier : on ne peut pas emprunter un livre déjà emprunté
    public Livre emprunter(Long id) {
        Livre livre = trouver(id);
        if (!livre.isDisponible()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Livre déjà emprunté");
        }
        livre.setDisponible(false);
        return livreRepository.save(livre);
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
