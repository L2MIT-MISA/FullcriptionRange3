package mg.scolarite.commun.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.util.Base64;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/**
 * Hachage et vérification des mots de passe avec PBKDF2.
 *
 * <p>Format stocké : {@code pbkdf2$<iterations>$<selBase64>$<hashBase64>}.</p>
 */
public final class MotDePasse
{
    public static final String PREFIXE = "pbkdf2";

    private static final String ALGORITHME = "PBKDF2WithHmacSHA256";
    private static final int ITERATIONS = 210_000;
    private static final int ITERATIONS_MAX = 2_000_000;
    private static final int TAILLE_SEL = 16;
    private static final int TAILLE_CLE = 256;
    private static final SecureRandom ALEATOIRE = new SecureRandom();

    private MotDePasse()
    {
    }

    public static String hacher(String motDePasse)
    {
        if (motDePasse == null || motDePasse.isEmpty())
        {
            throw new IllegalArgumentException("Le mot de passe ne peut pas être vide.");
        }

        byte[] sel = new byte[TAILLE_SEL];
        ALEATOIRE.nextBytes(sel);
        byte[] hash = calculer(motDePasse.toCharArray(), sel, ITERATIONS);
        Base64.Encoder encodeur = Base64.getEncoder();

        return PREFIXE + "$" + ITERATIONS + "$"
                + encodeur.encodeToString(sel) + "$"
                + encodeur.encodeToString(hash);
    }

    public static boolean verifier(String motDePasse, String hashStocke)
    {
        if (motDePasse == null || motDePasse.isEmpty()
                || hashStocke == null || hashStocke.isEmpty())
        {
            return false;
        }

        String[] parties = hashStocke.split("\\$", -1);
        if (parties.length != 4 || !PREFIXE.equals(parties[0]))
        {
            return false;
        }

        try
        {
            int iterations = Integer.parseInt(parties[1]);
            if (iterations <= 0 || iterations > ITERATIONS_MAX)
            {
                return false;
            }

            Base64.Decoder decodeur = Base64.getDecoder();
            byte[] sel = decodeur.decode(parties[2]);
            byte[] attendu = decodeur.decode(parties[3]);
            byte[] calcule = calculer(motDePasse.toCharArray(), sel, iterations);

            return MessageDigest.isEqual(attendu, calcule);
        }
        catch (IllegalArgumentException e)
        {
            return false;
        }
    }

    private static byte[] calculer(char[] motDePasse, byte[] sel, int iterations)
    {
        PBEKeySpec specification = new PBEKeySpec(motDePasse, sel, iterations, TAILLE_CLE);
        try
        {
            SecretKeyFactory fabrique = SecretKeyFactory.getInstance(ALGORITHME);
            return fabrique.generateSecret(specification).getEncoded();
        }
        catch (NoSuchAlgorithmException | InvalidKeySpecException e)
        {
            throw new IllegalStateException("Algorithme de hachage indisponible : " + ALGORITHME, e);
        }
        finally
        {
            specification.clearPassword();
        }
    }

    public static void main(String[] args)
    {
        if (args.length != 1 || args[0].isEmpty())
        {
            System.err.println("Usage : java mg.scolarite.commun.util.MotDePasse <mot-de-passe>");
            System.exit(1);
        }
        System.out.println(hacher(args[0]));
    }
}
