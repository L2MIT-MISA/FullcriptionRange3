package mg.scolarite.commun.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

/**
 * Jetons de protection contre les attaques CSRF.
 *
 * <p>Le jeton est tiré au hasard, conservé en session et renvoyé dans chaque
 * formulaire POST. La comparaison se fait en temps constant.</p>
 */
public final class JetonCsrf
{
    /** Nom du paramètre de formulaire et de l'attribut de session. */
    public static final String NOM = "csrf";

    private static final SecureRandom ALEATOIRE = new SecureRandom();
    private static final int TAILLE = 32;

    private JetonCsrf()
    {
    }

    /**
     * Tire un nouveau jeton, encodé en Base64 URL (utilisable tel quel en HTML).
     *
     * @return jeton aléatoire de 256 bits
     */
    public static String generer()
    {
        byte[] alea = new byte[TAILLE];
        ALEATOIRE.nextBytes(alea);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(alea);
    }

    /**
     * Vérifie que le jeton fourni correspond à celui attendu, en temps constant.
     *
     * @param attendu jeton conservé en session
     * @param fourni  jeton reçu dans la requête
     * @return true si les deux jetons concident
     */
    public static boolean estValide(String attendu, String fourni)
    {
        if (attendu == null || attendu.isEmpty() || fourni == null || fourni.isEmpty())
        {
            return false;
        }

        return MessageDigest.isEqual(
                attendu.getBytes(StandardCharsets.UTF_8),
                fourni.getBytes(StandardCharsets.UTF_8));
    }
}