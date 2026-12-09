package fr.unilasalle.mediatheque.repository;

import fr.unilasalle.mediatheque.modele.Emprunt;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpruntRepository extends JpaRepository<Emprunt, Long> {
}
