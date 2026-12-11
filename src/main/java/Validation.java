/**
 * Règles de validation des informations d'un livre.
 * Cette classe ne dépend ni de MySQL ni de la console : elle peut donc être
 * testée automatiquement avec JUnit.
 */
public class Validation {

    /** Un titre est valide s'il n'est pas null et contient au moins un caractère visible. */
    public static boolean titreValide(String titre) {
        return titre != null && !titre.trim().isEmpty();
    }
}
