package fr.unilasalle.mediatheque.service;

import fr.unilasalle.mediatheque.modele.Auteur;
import fr.unilasalle.mediatheque.modele.Livre;
import fr.unilasalle.mediatheque.repository.AuteurRepository;
import fr.unilasalle.mediatheque.repository.LivreRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class AuteurService {

    private final AuteurRepository auteurRepository;
    private final LivreRepository livreRepository;

    public AuteurService(AuteurRepository auteurRepository, LivreRepository livreRepository) {
        this.auteurRepository = auteurRepository;
        this.livreRepository = livreRepository;
    }

    public List<Auteur> lister() {
        return auteurRepository.findAll();
    }

    public Auteur trouver(Long id) {
        Optional<Auteur> auteur = auteurRepository.findById(id);
        if (auteur.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Auteur introuvable");
        }
        return auteur.get();
    }

    public Auteur creer(Auteur auteur) {
        return auteurRepository.save(auteur);
    }

    public List<Livre> livresDe(Long id) {
        trouver(id); // 404 si l'auteur n'existe pas
        return livreRepository.findByAuteurId(id);
    }
}
