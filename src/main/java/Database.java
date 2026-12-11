import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Fournit la connexion MySQL.
 *
 * Les paramètres sont lus (par ordre de priorité) :
 *   1. dans les variables d'environnement DB_URL, DB_USER, DB_PASSWORD ;
 *   2. dans le fichier config.properties (à la racine du projet, ignoré par Git) ;
 *   3. sinon valeurs par défaut (base locale, utilisateur root, mot de passe vide).
 *
 * Ainsi, le mot de passe n'est jamais écrit dans le code ni dans l'historique Git.
 */
public class Database {

    public static Connection getConnection() throws SQLException {
        Properties p = new Properties();
        try (FileInputStream in = new FileInputStream("config.properties")) {
            p.load(in);
        } catch (IOException e) {
            // pas de fichier : on utilisera les variables d'environnement / valeurs par défaut
        }

        String url = valeur("DB_URL", p, "db.url", "jdbc:mysql://localhost:3306/bibliotheque");
        String user = valeur("DB_USER", p, "db.user", "root");
        String password = valeur("DB_PASSWORD", p, "db.password", "");

        return DriverManager.getConnection(url, user, password);
    }

    private static String valeur(String env, Properties p, String cle, String defaut) {
        String v = System.getenv(env);
        if (v != null && !v.isEmpty()) {
            return v;
        }
        return p.getProperty(cle, defaut);
    }
}
