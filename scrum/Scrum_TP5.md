# TP5 — Gestion de projet Agile avec Scrum

**Tableau Trello à créer :** `Gestion de bibliothèque — Scrum`
(https://trello.com → *Create new board*). Ce document donne le contenu exact des listes et des cartes à y saisir.

## Rôles de l'équipe (3 à 5 étudiants — à compléter)

| Rôle | Personne |
|---|---|
| Product Owner | _à compléter_ |
| Scrum Master | _à compléter_ |
| Developer 1 | _à compléter_ |
| Developer 2 | _à compléter_ |

---

## Partie 1 — Product Backlog

Liste Trello : **Product Backlog** (une carte par User Story).

| ID | User Story |
|---|---|
| US1 | En tant que bibliothécaire, je veux ajouter un livre. |
| US2 | En tant que bibliothécaire, je veux modifier un livre. |
| US3 | En tant que bibliothécaire, je veux supprimer un livre. |
| US4 | En tant que bibliothécaire, je veux rechercher un livre. |
| US5 | En tant que bibliothécaire, je veux ajouter un adhérent. |
| US6 | En tant qu'adhérent, je veux emprunter un livre. |
| US7 | En tant qu'adhérent, je veux retourner un livre. |

## Partie 2 — Estimation et priorisation

À saisir dans chaque carte (étiquette = priorité, description = estimation). Les trois premières valeurs sont celles du sujet ; les autres sont la proposition de l'équipe.

| ID | User Story | Priorité | Estimation | Justification |
|---|---|---|---|---|
| US1 | Ajouter un livre | Haute | 3 points | (sujet) Sans livres, aucune autre fonction n'a de sens. |
| US2 | Modifier un livre | Haute | 2 points | (sujet) Corriger une erreur de saisie du catalogue. |
| US3 | Supprimer un livre | Moyenne | 2 points | (sujet) Utile mais moins urgent ; la suppression est simple. |
| US4 | Rechercher un livre | Moyenne | 3 points | Confort d'usage ; nécessite une requête `LIKE` et un affichage des résultats. |
| US5 | Ajouter un adhérent | Moyenne | 2 points | Même logique que US1 sur une autre table (`adherent`). |
| US6 | Emprunter un livre | Haute | 5 points | Cœur du métier de la bibliothèque ; touche 3 tables (`livre`, `adherent`, `emprunt`) et la disponibilité. |
| US7 | Retourner un livre | Haute | 3 points | Complète US6 ; mise à jour de `date_retour` et de la disponibilité. |
| US8 | Rechercher un livre par auteur | Moyenne | 2 points | Variante de US4 (même mécanisme, autre colonne). *(ajoutée en Partie 5)* |

**Q1. Pourquoi estime-t-on les User Stories en points plutôt qu'en heures ?**
Les points mesurent la **complexité relative** (effort, incertitude, risque) et non une durée. Une heure dépend de la personne qui fait le travail, de son expérience et des imprévus : l'estimation en heures donne une fausse précision et crée une pression « tenir le délai ». Les points sont stables dans l'équipe, se comparent entre stories (US6 = 5 est environ deux fois US2 = 2) et permettent de calculer la **vélocité** (points terminés par Sprint) pour planifier les Sprints suivants.

**Q2. Pourquoi faut-il prioriser le Product Backlog ?**
Les ressources d'une équipe sont limitées : on ne peut pas tout faire dans le premier Sprint. Prioriser permet de livrer **d'abord ce qui a le plus de valeur** pour l'utilisateur, de réduire les risques tôt, de respecter les dépendances (il faut des livres avant de les emprunter) et d'avoir un produit utilisable à chaque fin de Sprint. Le Product Owner peut aussi réordonner le backlog quand les besoins changent.

---

## Partie 3 — Planification du Sprint 1

Liste Trello : **Sprint 1** — on y déplace US1, US2, US3.

| ID | User Story | Estimation |
|---|---|---|
| US1 | Ajouter un livre | 3 points |
| US2 | Modifier un livre | 2 points |
| US3 | Supprimer un livre | 2 points |
| **Total** | | **7 points** |

**Objectif du Sprint 1 :** permettre au bibliothécaire d'ajouter, de modifier et de supprimer les livres du catalogue.

*(Ces trois stories correspondent au CRUD des livres déjà réalisé au TP3.)*

**Q3. Quelle est la différence entre le Product Backlog et le Sprint Backlog ?**
Le **Product Backlog** est la liste **complète et ordonnée** de tout ce que l'on veut dans le produit (US1 à US8…). Il évolue en permanence et appartient au Product Owner. Le **Sprint Backlog** est le **sous-ensemble** choisi pour un Sprint (ici US1–US3, 7 points) avec la façon de le réaliser (les tâches). Il est fixé pendant la planification et appartient à l'équipe de développement : on n'y ajoute pas de nouvelles stories en cours de Sprint.

---

## Partie 4 — Décomposition et suivi des tâches

### 4.1 Décomposition de US1 « Ajouter un livre »

| ID | Tâche | Assignée à |
|---|---|---|
| T1 | Identifier les informations nécessaires pour un livre (titre, auteur, année, disponibilité). | Developer 1 |
| T2 | Préparer la requête SQL d'insertion (`INSERT INTO livre (...) VALUES (?, ?, ?, ?)`). | Developer 2 |
| T3 | Implémenter le code Java/JDBC (`PreparedStatement`). | Developer 1 |
| T4 | Tester l'ajout du livre (cas valide, titre vide…). | Developer 2 |

### 4.2 Tableau de suivi

Créer les listes : **TODO → IN PROGRESS → TEST → DONE**. Toutes les tâches commencent dans TODO.

| Étape | TODO | IN PROGRESS | TEST | DONE |
|---|---|---|---|---|
| Début du Sprint | T1, T2, T3, T4 | | | |
| Jour 1 | T3, T4 | T1, T2 | | |
| Jour 2 (T2 bloquée, voir 4.3) | T4 | T2 | T1 | |
| Jour 3 | T4 | T3 | T2 | T1 |
| Jour 4 | | | T3, T4 | T1, T2 |
| Fin du Sprint | | | | T1, T2, T3, T4 |

### 4.3 Daily Scrum simulé (T2 bloquée)

- **Problème :** la requête d'insertion de T2 renvoie une erreur SQL (ex. nombre de `?` différent du nombre de colonnes, ou nom de colonne incorrect comme `disponibilité` au lieu de `disponibilite`).
- **Solution proposée :** comparer la requête avec le schéma réel (`DESCRIBE livre;` dans MySQL Workbench), la tester d'abord directement dans Workbench avec des valeurs fixes, puis la reprendre dans Java avec les `?`.
- **Action décidée :** Developer 2 teste la requête dans Workbench aujourd'hui ; le Scrum Master organise 15 minutes d'aide à deux (pair programming) avec Developer 1 si l'erreur persiste ; la carte T2 reçoit l'étiquette « Bloquée » jusqu'à résolution.

**Q4. Quel est l'objectif du Daily Scrum ?**
C'est une réunion **courte (15 min maximum)**, chaque jour, pour que l'équipe **se synchronise** : ce qui a été fait depuis hier, ce qui est prévu aujourd'hui, et les **obstacles**. Il permet de détecter tôt les blocages (comme T2) et d'adapter le plan du jour vers l'objectif du Sprint. Ce n'est pas un compte rendu au chef, ni une réunion de résolution détaillée.

---

## Partie 5 — Sprint Review et Sprint Retrospective

### 5.1 Sprint Review

**Résultat présenté (Sprint 1) :** application console Java/JDBC/MySQL qui permet d'ajouter (US1), modifier (US2) et supprimer (US3) des livres, avec validation du titre et message « livre introuvable » si l'ID n'existe pas. Objectif du Sprint atteint : 7 points livrés sur 7.

**Nouvelle demande du Product Owner :** « Je veux pouvoir rechercher un livre par auteur. »

| ID | User Story | Priorité | Estimation |
|---|---|---|---|
| US8 | En tant que bibliothécaire, je veux rechercher un livre par auteur afin de retrouver facilement les livres écrits par cet auteur. | Moyenne | 2 points |

→ Carte US8 ajoutée à la liste **Product Backlog** (et non au Sprint 1).

**Q5. Pourquoi ajoute-t-on cette nouvelle demande au Product Backlog plutôt que de l'intégrer automatiquement au Sprint terminé ?**
Le Sprint est **terminé** : son périmètre est figé pour protéger l'objectif et la qualité de la livraison. Une nouvelle demande doit d'abord être **estimée et priorisée** par rapport aux autres (US4 à US7) ; c'est le Product Owner qui décide, lors de la prochaine planification, si elle entre dans le Sprint 2. Intégrer chaque demande « à chaud » casserait la prévisibilité (vélocité) et l'engagement de l'équipe.

### 5.2 Sprint Retrospective

À enregistrer dans une carte Trello intitulée **Sprint Retrospective** (réponses de l'équipe à confirmer et adapter à votre vécu) :

1. **Qu'est-ce qui s'est bien passé ?** La répartition des tâches T1–T4 était claire ; le tableau TODO → DONE a rendu l'avancement visible ; les tests manuels (tests.txt) ont permis de trouver les bugs avant la Review.
2. **Quelle difficulté avez-vous rencontrée ?** La requête SQL bloquée (T2) a retardé T3 d'une demi-journée ; nous avons découvert tard que « modifier/supprimer un ID inexistant » affichait un faux succès.
3. **Quelle amélioration proposez-vous pour le prochain Sprint ?** Définir une *Definition of Done* commune (code + test réussi + commit Git + CI verte) ; tester les requêtes SQL dans Workbench avant de les coder ; écrire les cas de test dès la planification du Sprint.

---

## Récapitulatif — contenu final du tableau Trello

| Liste | Cartes |
|---|---|
| Product Backlog | US4, US5, US6, US7, US8 |
| Sprint 1 | US1, US2, US3 (objectif du Sprint dans la description de la liste) |
| TODO | *(vide à la fin)* |
| IN PROGRESS | *(vide à la fin)* |
| TEST | *(vide à la fin)* |
| DONE | T1, T2, T3, T4 |
| *(carte libre)* | Sprint Retrospective |
