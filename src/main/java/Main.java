import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Gestion des livres - CRUD avec validation et gestion des erreurs.
 */
public class Main {

    static Connection con;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        try {
            con = Database.getConnection();
            System.out.println("Connexion réussie à MySQL");

            int choix;
            do {
                afficherMenu();
                choix = lireEntier("Votre choix : ");

                switch (choix) {
                    case 1 -> ajouterLivre();
                    case 2 -> afficherLivres();
                    case 3 -> modifierLivre();
                    case 4 -> supprimerLivre();
                    case 5 -> rechercherLivre();
                    case 6 -> System.out.println("Au revoir !");
                    default -> System.out.println("Choix invalide !");
                }
            } while (choix != 6);

            con.close();

        } catch (NoSuchElementException e) {
            // Entrée standard fermée (ex. conteneur lancé sans terminal interactif)
            System.out.println();
            System.out.println("Fin de l'entrée standard : arrêt de l'application.");
        } catch (SQLException e) {
            System.out.println("Erreur de connexion à MySQL !");
            e.printStackTrace();
        }
    }

    static void afficherMenu() {
        System.out.println();
        System.out.println("=================================");
        System.out.println("        GESTION DES LIVRES");
        System.out.println("=================================");
        System.out.println();
        System.out.println("1. Ajouter un livre");
        System.out.println("2. Afficher les livres");
        System.out.println("3. Modifier un livre");
        System.out.println("4. Supprimer un livre");
        System.out.println("5. Rechercher un livre");
        System.out.println("6. Quitter");
        System.out.println();
    }

    // ---------- CREATE ----------
    static void ajouterLivre() {
        System.out.println();
        System.out.println("----- AJOUT D'UN LIVRE -----");
        System.out.println();

        String titre = lireTexte("Titre : ");
        if (!Validation.titreValide(titre)) {
            System.out.println("Erreur : le titre est obligatoire.");
            return;
        }
        String auteur = lireTexte("Auteur : ");
        int annee = lireEntier("Année : ");
        boolean disponibilite = lireEntier("Disponibilité (1=oui, 0=non) : ") == 1;

        String sql = "INSERT INTO livre (titre, auteur, annee, disponibilite) VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, titre);
            ps.setString(2, auteur);
            ps.setInt(3, annee);
            ps.setBoolean(4, disponibilite);
            ps.executeUpdate();

            System.out.println();
            System.out.println("Livre ajouté avec succès.");

        } catch (SQLException e) {
            System.out.println("Erreur lors de l'ajout du livre !");
            e.printStackTrace();
        }
    }

    // ---------- READ ----------
    static void afficherLivres() {
        System.out.println();
        System.out.println("===== LISTE DES LIVRES =====");

        try (PreparedStatement ps = con.prepareStatement("SELECT * FROM livre");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println();
                System.out.println("ID : " + rs.getInt("id_livre"));
                System.out.println("Titre : " + rs.getString("titre"));
                System.out.println("Auteur : " + rs.getString("auteur"));
                System.out.println("Année : " + rs.getInt("annee"));
                System.out.println("Disponibilité : "
                        + (rs.getBoolean("disponibilite") ? "Disponible" : "Indisponible"));
                System.out.println();
                System.out.println("----------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Erreur lors de l'affichage des livres !");
            e.printStackTrace();
        }
    }

    // ---------- UPDATE ----------
    static void modifierLivre() {
        System.out.println();
        System.out.println("----- MODIFICATION D'UN LIVRE -----");
        System.out.println();

        int id = lireEntier("ID du livre à modifier : ");
        System.out.println();

        String titre = lireTexte("Nouveau titre : ");
        if (!Validation.titreValide(titre)) {
            System.out.println("Erreur : le titre est obligatoire.");
            return;
        }
        String auteur = lireTexte("Nouvel auteur : ");
        int annee = lireEntier("Nouvelle année : ");
        boolean disponibilite = lireEntier("Nouvelle disponibilité (1=oui, 0=non) : ") == 1;

        String sql = "UPDATE livre SET titre = ?, auteur = ?, annee = ?, disponibilite = ? "
                   + "WHERE id_livre = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, titre);
            ps.setString(2, auteur);
            ps.setInt(3, annee);
            ps.setBoolean(4, disponibilite);
            ps.setInt(5, id);
            int lignesModifiees = ps.executeUpdate();

            System.out.println();
            if (lignesModifiees > 0) {
                System.out.println("Livre modifié avec succès.");
            } else {
                System.out.println("Erreur : livre introuvable.");
            }

        } catch (SQLException e) {
            System.out.println("Erreur lors de la modification du livre !");
            e.printStackTrace();
        }
    }

    // ---------- DELETE ----------
    static void supprimerLivre() {
        System.out.println();
        System.out.println("----- SUPPRESSION D'UN LIVRE -----");
        System.out.println();

        int id = lireEntier("ID du livre à supprimer : ");

        try (PreparedStatement ps = con.prepareStatement("DELETE FROM livre WHERE id_livre = ?")) {
            ps.setInt(1, id);
            int lignesSupprimees = ps.executeUpdate();

            System.out.println();
            if (lignesSupprimees > 0) {
                System.out.println("Livre supprimé avec succès.");
            } else {
                System.out.println("Erreur : livre introuvable.");
            }

        } catch (SQLException e) {
            System.out.println("Erreur lors de la suppression du livre !");
            e.printStackTrace();
        }
    }

    // ---------- RECHERCHE (amélioration individuelle - option D) ----------
    static void rechercherLivre() {
        System.out.println();
        System.out.println("----- RECHERCHE D'UN LIVRE -----");
        System.out.println();

        String motCle = lireTexte("Titre (ou partie du titre) : ");
        if (!Validation.titreValide(motCle)) {
            System.out.println("Erreur : saisissez un titre à rechercher.");
            return;
        }

        String sql = "SELECT * FROM livre WHERE titre LIKE ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + motCle + "%");

            try (ResultSet rs = ps.executeQuery()) {
                int nb = 0;
                while (rs.next()) {
                    nb++;
                    System.out.println();
                    System.out.println("ID : " + rs.getInt("id_livre"));
                    System.out.println("Titre : " + rs.getString("titre"));
                    System.out.println("Auteur : " + rs.getString("auteur"));
                    System.out.println("Année : " + rs.getInt("annee"));
                    System.out.println("Disponibilité : "
                            + (rs.getBoolean("disponibilite") ? "Disponible" : "Indisponible"));
                    System.out.println();
                    System.out.println("----------------------------");
                }
                if (nb == 0) {
                    System.out.println("Aucun livre trouvé.");
                } else {
                    System.out.println(nb + " livre(s) trouvé(s).");
                }
            }

        } catch (SQLException e) {
            System.out.println("Erreur lors de la recherche !");
            e.printStackTrace();
        }
    }

    // ---------- Saisie ----------
    static String lireTexte(String message) {
        System.out.print(message);
        return sc.nextLine().trim();
    }

    static int lireEntier(String message) {
        while (true) {
            System.out.print(message);
            String ligne = sc.nextLine().trim();
            try {
                return Integer.parseInt(ligne);
            } catch (NumberFormatException e) {
                System.out.println("Veuillez saisir un nombre entier.");
            }
        }
    }
}
