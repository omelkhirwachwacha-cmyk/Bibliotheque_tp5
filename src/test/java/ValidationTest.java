import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Initiation à JUnit : vérifier automatiquement qu'un titre obligatoire est bien contrôlé.
 * Principe : valeur obtenue -> assertEquals(...) -> valeur attendue -> PASS ou FAIL.
 */
class ValidationTest {

    @Test
    void testExemple() {
        int resultat = 2 + 2;
        assertEquals(4, resultat);
    }

    @Test
    void titreNormalEstAccepte() {
        assertTrue(Validation.titreValide("Java"));
    }

    @Test
    void titreVideEstRefuse() {
        assertFalse(Validation.titreValide(""));
    }

    @Test
    void titreAvecEspacesSeulementEstRefuse() {
        assertFalse(Validation.titreValide("   "));
    }

    @Test
    void titreNullEstRefuse() {
        assertFalse(Validation.titreValide(null));
    }
}
