# Médiathèque : projet de départ

Projet de départ du module POO & Java (UniLaSalle Amiens, I3ARIOC 2026-2027).
Spring Boot 4, Java 25, Maven.

**Branche `etape-4` : le corrigé de la séance M4.** La classe `Livre`, le
contrôleur `LivreController` avec `GET /api/livres` et `GET /api/livres/compte`,
et une collection Bruno dans `bruno/`.

## Récupérer le projet

Le bouton **Use this template** en haut de cette page crée une copie dans votre
compte GitHub. Clonez ensuite votre copie :

```bash
git clone https://github.com/votre-compte/mediatheque.git
```

Sans compte GitHub : **Code > Download ZIP**, puis décompressez l'archive.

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
pom.xml                         le projet pour Maven : Java 25, dépendances
src/main/java/fr/unilasalle/mediatheque/
    MediathequeApplication.java le point de départ, à ne pas modifier
    modele/Livre.java           un livre : titre, auteur, année
    web/LivreController.java    les adresses /api/livres
src/main/resources/
    application.properties      les réglages
bruno/                          les requêtes à ouvrir dans Bruno
```

## Adresses

| Méthode | URL | Rôle | Réponse |
|---|---|---|---|
| GET | `/api/livres` | Liste des livres | `[{"titre":"Les Misérables","auteur":"Victor Hugo","annee":1862}, ...]` |
| GET | `/api/livres/compte` | Nombre de livres | `3` |

Dans Bruno : **Open Collection**, puis choisissez le dossier `bruno/` du projet.

Toutes vos classes vont dans `fr.unilasalle.mediatheque` ou un de ses
sous-packages. En dehors, Spring ne les voit pas.

## Corrigés

Le corrigé de chaque séance est publié après la séance, sur une branche :
`etape-4` pour M4, et ainsi de suite. Sur GitHub, choisissez la branche dans le
menu **main** en haut à gauche ; **Code > Download ZIP** télécharge alors le
corrigé. Avec Git :

```bash
git fetch https://github.com/Scarwxk/mediatheque-depart.git etape-4
git checkout -b etape-4 FETCH_HEAD
```
