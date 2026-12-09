package fr.unilasalle.mediatheque.repository;

import fr.unilasalle.mediatheque.modele.Document;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DocumentRepository extends JpaRepository<Document, Long> {
}
