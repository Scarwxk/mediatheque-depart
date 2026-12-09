package fr.unilasalle.mediatheque.web;

import fr.unilasalle.mediatheque.modele.Auteur;
import fr.unilasalle.mediatheque.modele.Livre;
import fr.unilasalle.mediatheque.service.AuteurService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/auteurs")
public class AuteurController {

    private final AuteurService auteurService;

    public AuteurController(AuteurService auteurService) {
        this.auteurService = auteurService;
    }

    @GetMapping
    public List<Auteur> lister() {
        return auteurService.lister();
    }

    @GetMapping("/{id}")
    public Auteur trouver(@PathVariable Long id) {
        return auteurService.trouver(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Auteur creer(@Valid @RequestBody Auteur auteur) {
        return auteurService.creer(auteur);
    }

    @GetMapping("/{id}/livres")
    public List<Livre> livres(@PathVariable Long id) {
        return auteurService.livresDe(id);
    }
}
