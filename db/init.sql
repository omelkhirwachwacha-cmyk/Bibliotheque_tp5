-- Exécuté automatiquement au premier démarrage du conteneur MySQL (docker-compose).
-- Reprend le schéma du TP1 avec 10 livres d'exemple (sans doublons).

CREATE DATABASE IF NOT EXISTS bibliotheque CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE bibliotheque;

CREATE TABLE IF NOT EXISTS livre (
  id_livre INT PRIMARY KEY AUTO_INCREMENT,
  titre VARCHAR(50) NOT NULL,
  auteur VARCHAR(100) NOT NULL,
  annee INT NOT NULL,
  disponibilite BOOL NOT NULL
);

CREATE TABLE IF NOT EXISTS adherent (
  id_adherent INT PRIMARY KEY AUTO_INCREMENT,
  nom VARCHAR(50) NOT NULL,
  prenom VARCHAR(50) NOT NULL,
  email VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS emprunt (
  id_emprunt INT PRIMARY KEY AUTO_INCREMENT,
  id_livre INT,
  id_adherent INT,
  date_emprunt DATE NOT NULL,
  date_retour DATE NULL,
  CONSTRAINT fk1 FOREIGN KEY (id_livre) REFERENCES livre (id_livre),
  CONSTRAINT fk2 FOREIGN KEY (id_adherent) REFERENCES adherent (id_adherent)
);

INSERT INTO livre (titre, auteur, annee, disponibilite) VALUES
  ('Java pour debutants', 'Amira Taleb', 2022, 1),
  ('Programmation Python', 'Sarra Ben Ali', 2023, 1),
  ('Bases de donnees MySQL', 'Ahmed Trabelsi', 2021, 0),
  ('Genie logiciel', 'Jihen Ahmed', 2020, 1),
  ('Algorithmique', 'Nadia Masnour', 2022, 1),
  ('Programmation Web', 'Karim Salah', 2024, 0),
  ('Intelligence artificielle', 'Amine Khelifi', 2023, 1),
  ('Reseaux informatiques', 'Leila Haddad', 2021, 1),
  ('Securite informatique', 'Mohamed Ali', 2024, 0),
  ('Systemes distribues', 'Ali Ben Amor', 2020, 1);

INSERT INTO adherent (nom, prenom, email) VALUES
  ('Ben Salah', 'Ahmed', 'ahmed.bensalah@gmail.com'),
  ('Trabelsi', 'Mariem', 'mariem.trabelsi@gmail.com'),
  ('Mansour', 'Youssef', 'youssef.mansour@gmail.com'),
  ('Haddad', 'Ines', 'ines.haddad@gmail.com'),
  ('Khelifi', 'Sami', 'sami.khelifi@gmail.com');
