package fr.unilasalle.mediatheque.web;

import fr.unilasalle.mediatheque.modele.Livre;
import fr.unilasalle.mediatheque.repository.LivreRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/livres")
public class LivreController {

    private final LivreRepository livreRepository;

    // Spring fournit le repository au moment de créer le contrôleur
    public LivreController(LivreRepository livreRepository) {
        this.livreRepository = livreRepository;
    }

    @GetMapping
    public List<Livre> lister() {
        return livreRepository.findAll();
    }

    @GetMapping("/compte")
    public long compter() {
        return livreRepository.count();
    }

    @GetMapping("/recherche")
    public List<Livre> rechercher(@RequestParam String mot) {
        return livreRepository.findByTitreContainingIgnoreCase(mot);
    }

    @GetMapping("/{id}")
    public Livre trouver(@PathVariable Long id) {
        Optional<Livre> livre = livreRepository.findById(id);
        if (livre.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Livre introuvable");
        }
        return livre.get();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Livre creer(@RequestBody Livre livre) {
        return livreRepository.save(livre);
    }

    @PutMapping("/{id}")
    public Livre modifier(@PathVariable Long id, @RequestBody Livre nouveau) {
        Livre livre = trouver(id);
        livre.setTitre(nouveau.getTitre());
        livre.setAuteur(nouveau.getAuteur());
        livre.setAnnee(nouveau.getAnnee());
        return livreRepository.save(livre);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimer(@PathVariable Long id) {
        Livre livre = trouver(id);
        livreRepository.delete(livre);
    }
}
