package fr.unilasalle.mediatheque.service;

import fr.unilasalle.mediatheque.modele.Film;
import fr.unilasalle.mediatheque.repository.FilmRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class FilmService {

    private final FilmRepository filmRepository;
    private final AuteurService auteurService;

    public FilmService(FilmRepository filmRepository, AuteurService auteurService) {
        this.filmRepository = filmRepository;
        this.auteurService = auteurService;
    }

    public List<Film> lister() {
        return filmRepository.findAll();
    }

    public Film trouver(Long id) {
        Optional<Film> film = filmRepository.findById(id);
        if (film.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Film introuvable");
        }
        return film.get();
    }

    public Film creer(Film film) {
        film.setAuteur(auteurService.trouver(film.getAuteur().getId()));
        return filmRepository.save(film);
    }
}
