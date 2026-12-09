package fr.unilasalle.mediatheque.repository;

import fr.unilasalle.mediatheque.modele.Livre;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LivreRepository extends JpaRepository<Livre, Long> {

    // Spring écrit la requête SQL à partir du nom de la méthode
    List<Livre> findByTitreContainingIgnoreCase(String mot);

    // "AuteurId" : l'attribut id de l'attribut auteur
    List<Livre> findByAuteurId(Long auteurId);
}
