package fr.unilasalle.mediatheque.web;

import fr.unilasalle.mediatheque.modele.Film;
import fr.unilasalle.mediatheque.service.FilmService;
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
@RequestMapping("/api/films")
public class FilmController {

    private final FilmService filmService;

    public FilmController(FilmService filmService) {
        this.filmService = filmService;
    }

    @GetMapping
    public List<Film> lister() {
        return filmService.lister();
    }

    @GetMapping("/{id}")
    public Film trouver(@PathVariable Long id) {
        return filmService.trouver(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Film creer(@Valid @RequestBody Film film) {
        return filmService.creer(film);
    }
}
