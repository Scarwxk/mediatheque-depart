# Médiathèque : corrigé de l'étape 7

Projet du module POO & Java (UniLaSalle Amiens, I3ARIOC 2026-2027).
Spring Boot 4, Java 25, Maven, base H2 en mémoire.

**Branche `etape-7` : le corrigé de la séance M7.** Par rapport à
`etape-6` : les entités `Auteur` et `Emprunt`, la relation `@ManyToOne`, les livres d'un auteur.

## Ouvrir dans IntelliJ IDEA

1. **File > Open**, puis choisissez le dossier du projet : le dossier, pas le zip.
2. IntelliJ reconnaît un projet Maven et télécharge les bibliothèques.
   Attendez que la barre de progression en bas de la fenêtre disparaisse.
3. Vérifiez Java 25 : **File > Project Structure > Project**, champ **SDK**.
4. Ouvrez `src/main/java/fr/unilasalle/mediatheque/MediathequeApplication.java`
   et cliquez sur le triangle vert à gauche de `public class`.

La console affiche `Started MediathequeApplication`. Ouvrez
http://localhost:8080/api/livres : le navigateur affiche la liste en JSON.

Sans IntelliJ, depuis le dossier du projet :

```bash
./mvnw spring-boot:run        # Windows : mvnw.cmd spring-boot:run
```

## Contenu

```
pom.xml                             le projet pour Maven : Java 25, dépendances
src/main/java/fr/unilasalle/mediatheque/
    MediathequeApplication.java     le point de départ, à ne pas modifier
    modele/
        Auteur.java                 l'entité Auteur
        Emprunt.java                un emprunt : un livre, un emprunteur, une date de retour
        Livre.java                  l'entité Livre, une table de la base
    repository/
        AuteurRepository.java       l'accès à la table auteur
        EmpruntRepository.java      l'accès à la table emprunt
        LivreRepository.java        l'accès à la table livre
    service/
        AuteurService.java          les règles métier des auteurs
        LivreService.java           les règles métier des livres
    web/
        AuteurController.java       les adresses /api/auteurs
        LivreController.java        les adresses /api/livres
src/main/resources/
    application.properties          les réglages
    data.sql                        les données chargées à chaque démarrage
bruno/                              les requêtes à ouvrir dans Bruno
```

## Adresses

| Méthode | URL | Rôle |
|---|---|---|
| GET | `/api/livres` | Liste des livres |
| GET | `/api/livres/compte` | Nombre de livres |
| GET | `/api/livres/recherche?mot=prince` | Livres dont le titre contient le mot |
| GET | `/api/livres/{id}` | Un livre (404 s'il n'existe pas) |
| POST | `/api/livres` | Crée un livre (201, 400 si le titre est vide). Corps : `{"titre": "Germinal", "annee": 1885, "auteur": {"id": 1}}` |
| PUT | `/api/livres/{id}` | Modifie un livre |
| DELETE | `/api/livres/{id}` | Supprime un livre (204) |
| POST | `/api/livres/{id}/emprunt?emprunteur=Alice` | Emprunte un livre pour 21 jours (409 s'il est déjà emprunté) |
| POST | `/api/livres/{id}/retour` | Rend un livre (409 s'il n'était pas emprunté) |
| GET | `/api/auteurs` | Liste des auteurs |
| GET | `/api/auteurs/{id}` | Un auteur |
| POST | `/api/auteurs` | Crée un auteur (201). Corps : `{"nom": "Émile Zola"}` |
| GET | `/api/auteurs/{id}/livres` | Livres d'un auteur |

## Base de données

H2 en mémoire : la base est recréée à chaque lancement à partir de `src/main/resources/data.sql`.
Console H2 : http://localhost:8080/h2-console, URL JDBC `jdbc:h2:mem:mediatheque`, utilisateur `sa`, sans mot de passe.

## Bruno

Dans Bruno : **Open Collection**, puis choisissez le dossier `bruno/` du projet.
Une requête par adresse, rangées dans `livres/`, `auteurs/`, y compris
les cas d'erreur (404, 400, 409). Les requêtes qui modifient la base se rejouent
après un redémarrage : la base repart de `data.sql`.

## Corrigés

Le corrigé de chaque séance est sur une branche : `etape-4` pour M4, et ainsi
de suite. Sur GitHub, choisissez la branche dans le menu des branches en haut à
gauche ; **Code > Download ZIP** télécharge alors le corrigé.
