INSERT INTO auteur (nom) VALUES ('Victor Hugo');
INSERT INTO auteur (nom) VALUES ('Antoine de Saint-Exupéry');
INSERT INTO auteur (nom) VALUES ('Albert Camus');
INSERT INTO auteur (nom) VALUES ('Agnès Varda');
INSERT INTO auteur (nom) VALUES ('Jacques Tati');

-- Une seule table pour les livres et les films. La colonne dtype dit lequel.
INSERT INTO document (dtype, titre, annee, disponible, auteur_id, nb_pages) VALUES ('Livre', 'Les Misérables', 1862, TRUE, 1, 1488);
INSERT INTO document (dtype, titre, annee, disponible, auteur_id, nb_pages) VALUES ('Livre', 'Notre-Dame de Paris', 1831, TRUE, 1, 940);
INSERT INTO document (dtype, titre, annee, disponible, auteur_id, nb_pages) VALUES ('Livre', 'Le Petit Prince', 1943, FALSE, 2, 96);
INSERT INTO document (dtype, titre, annee, disponible, auteur_id, nb_pages) VALUES ('Livre', 'L''Étranger', 1942, TRUE, 3, 184);
INSERT INTO document (dtype, titre, annee, disponible, auteur_id, duree_minutes) VALUES ('Film', 'Cléo de 5 à 7', 1962, TRUE, 4, 90);
INSERT INTO document (dtype, titre, annee, disponible, auteur_id, duree_minutes) VALUES ('Film', 'Mon oncle', 1958, TRUE, 5, 116);
