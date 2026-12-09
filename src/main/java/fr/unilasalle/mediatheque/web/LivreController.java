package fr.unilasalle.mediatheque.web;

import fr.unilasalle.mediatheque.modele.Emprunt;
import fr.unilasalle.mediatheque.modele.Livre;
import fr.unilasalle.mediatheque.service.LivreService;
import jakarta.validation.Valid;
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

import java.util.List;

@RestController
@RequestMapping("/api/livres")
public class LivreController {

    private final LivreService livreService;

    public LivreController(LivreService livreService) {
        this.livreService = livreService;
    }

    @GetMapping
    public List<Livre> lister() {
        return livreService.lister();
    }

    @GetMapping("/compte")
    public long compter() {
        return livreService.compter();
    }

    @GetMapping("/recherche")
    public List<Livre> rechercher(@RequestParam String mot) {
        return livreService.rechercher(mot);
    }

    @GetMapping("/{id}")
    public Livre trouver(@PathVariable Long id) {
        return livreService.trouver(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Livre creer(@Valid @RequestBody Livre livre) {
        return livreService.creer(livre);
    }

    @PutMapping("/{id}")
    public Livre modifier(@PathVariable Long id, @Valid @RequestBody Livre livre) {
        return livreService.modifier(id, livre);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimer(@PathVariable Long id) {
        livreService.supprimer(id);
    }

    @PostMapping("/{id}/emprunt")
    public Emprunt emprunter(@PathVariable Long id, @RequestParam String emprunteur) {
        return livreService.emprunter(id, emprunteur);
    }

    @PostMapping("/{id}/retour")
    public Livre retourner(@PathVariable Long id) {
        return livreService.retourner(id);
    }
}
