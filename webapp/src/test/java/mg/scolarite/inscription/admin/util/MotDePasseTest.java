package mg.scolarite.inscription.admin.util;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MotDePasseTest
{
    
    private static final String HASH_ADMIN =
            "pbkdf2$210000$pC9A/bKeGinYG7vndvHq0A==$pSghy4DqjGarQ9mVcLoaaozfcImwikajTaV0Fifw65o=";

    
    @Test
    void hashConnuValideLeMotDePasseDeDemo()
    {
        assertTrue(MotDePasse.verifier("admin1234", HASH_ADMIN));
    }

    
    @Test
    void mauvaisMotDePasseOuHashInvalideEstRefuse()
    {
        assertFalse(MotDePasse.verifier("mauvais", HASH_ADMIN));
        assertFalse(MotDePasse.verifier("admin1234", "format-invalide"));
        assertFalse(MotDePasse.verifier(null, HASH_ADMIN));
    }
}
