package mg.scolarite.commun.util;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Base64;

import org.junit.jupiter.api.Test;

/**
 * Vérifie la génération et la comparaison des jetons CSRF.
 */
class JetonCsrfTest
{
    @Test
    void genereUnJetonUtilisableDansUnFormulaire()
    {
        String jeton = JetonCsrf.generer();

        assertTrue(jeton.matches("[A-Za-z0-9_-]+"), "Base64 URL attendu, obtenu : " + jeton);
        assertTrue(Base64.getUrlDecoder().decode(jeton).length >= 16, "au moins 128 bits aléatoires");
    }

    @Test
    void tireDesJetonsDifferents()
    {
        assertNotEquals(JetonCsrf.generer(), JetonCsrf.generer());
    }

    @Test
    void accepteLeJetonAttendu()
    {
        assertTrue(JetonCsrf.estValide("abcdefghijklmnop", "abcdefghijklmnop"));
    }

    @Test
    void refuseUnJetonManquantFauxOuTropCourt()
    {
        assertFalse(JetonCsrf.estValide("abcdefghijklmnop", null));
        assertFalse(JetonCsrf.estValide("abcdefghijklmnop", ""));
        assertFalse(JetonCsrf.estValide("abcdefghijklmnop", "abcdefghijklmno"));
        assertFalse(JetonCsrf.estValide(null, "abcdefghijklmnop"));
    }
}