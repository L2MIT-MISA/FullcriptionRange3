package mg.scolarite.inscription.admin.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.Base64;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public final class MotDePasse
{
    
    public static final String PREFIXE = "pbkdf2";
    
    private static final String ALGORITHME = "PBKDF2WithHmacSHA256";
    
    private static final int ITERATIONS_MAX = 2_000_000;
    
    private static final int TAILLE_CLE = 256;

    
    private MotDePasse()
    {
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
}
