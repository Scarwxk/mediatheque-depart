package fr.unilasalle.mediatheque.repository;

import fr.unilasalle.mediatheque.modele.Film;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FilmRepository extends JpaRepository<Film, Long> {
}
