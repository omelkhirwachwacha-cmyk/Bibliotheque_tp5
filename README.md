# Bibliothèque — TP5 (Scrum, Docker, CI/CD)

Application console Java + JDBC + MySQL (gestion des livres), organisée avec Scrum, conteneurisée avec Docker et testée automatiquement par GitHub Actions.

```
Bibliotheque_TP5
├── pom.xml                      Maven : dépendances (MySQL, JUnit 5) + jar exécutable
├── src/main/java                Main, Database, Validation
├── src/test/java                ValidationTest (JUnit 5)
├── db/init.sql                  schéma + données d'exemple (chargé par Docker)
├── Dockerfile                   image de l'application
├── docker-compose.yml           services : db (MySQL) + app (Java)
├── .github/workflows/java.yml   CI : checkout -> setup-java -> mvn test
├── scrum/Scrum_TP5.md           Product Backlog, Sprint 1, tâches, Review, Rétrospective
├── .env.example                 modèle du fichier .env (mot de passe MySQL)
└── config.properties.example    modèle pour lancer l'appli depuis Eclipse
```

## 1. Ouvrir dans Eclipse
`File > Import > Maven > Existing Maven Projects` → dossier `Bibliotheque_TP5` → Finish.
(Eclipse for Java Developers contient déjà Maven : m2e.)

- Lancer l'appli : clic droit sur `Main.java` > *Run As > Java Application*
  (elle lit `config.properties` : copier `config.properties.example` en `config.properties`).
- Lancer les tests : clic droit sur le projet > *Run As > Maven test* (ou sur `ValidationTest` > *Run As > JUnit Test*).

## 2. Docker (Docker Desktop requis)
```
copy .env.example .env          # puis éditer .env : MYSQL_ROOT_PASSWORD=...
docker compose up -d db         # démarre MySQL + crée la base (db/init.sql)
docker compose run --rm app     # lance l'application (menu interactif)
docker compose down             # arrête (ajouter -v pour effacer les données)
```
L'application trouve MySQL grâce aux variables `DB_URL`, `DB_USER`, `DB_PASSWORD` définies dans `docker-compose.yml` (`db` = nom du service).
MySQL du conteneur est exposé sur le port **3307** de votre PC (le MySQL installé localement garde le 3306).

## 3. GitHub + CI
```
git init
git add .
git commit -m "TP5 : Scrum, Docker, CI"
git branch -M main
git remote add origin https://github.com/<votre-compte>/<depot>.git
git push -u origin main
```
Sur GitHub, onglet **Actions** : le workflow *Java CI* se lance et affiche ✔ SUCCESS ou ✘ FAILURE.
Les fichiers `.env` et `config.properties` (mots de passe) sont dans `.gitignore` et ne sont donc pas publiés.
