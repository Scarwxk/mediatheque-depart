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
    private final AuteurService auteurService;

    public LivreService(LivreRepository livreRepository, AuteurService auteurService) {
        this.livreRepository = livreRepository;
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
        livre.setNbPages(nouveau.getNbPages());
        return livreRepository.save(livre);
    }

    public void supprimer(Long id) {
        Livre livre = trouver(id);
        livreRepository.delete(livre);
    }
}
