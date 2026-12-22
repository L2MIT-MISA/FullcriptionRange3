package mg.scolarite.commun.service;

import mg.scolarite.commun.modele.Administrateur;

final class AdminSupport
{
    private AdminSupport()
    {
    }

    static String texte(String valeur)
    {
        return valeur == null || valeur.isBlank() ? null : valeur.trim();
    }

    static String exigerTexte(String valeur, String message)
    {
        String resultat = texte(valeur);
        if (resultat == null)
        {
            throw new IllegalArgumentException(message);
        }
        return resultat;
    }

    static void exigerLongueur(String valeur, int max, String message)
    {
        if (valeur != null && valeur.length() > max)
        {
            throw new IllegalArgumentException(message);
        }
    }

    static String exigerNiveau(String niveau)
    {
        String valeur = texte(niveau);
        if (!"L1".equals(valeur) && !"M1".equals(valeur))
        {
            throw new IllegalArgumentException("Le niveau doit être L1 ou M1.");
        }
        return valeur;
    }

    static String mentionCompte(Administrateur connecte)
    {
        String mention = texte(connecte.getMention());
        if (mention == null)
        {
            throw new IllegalArgumentException("Votre compte n'est associé à aucune mention.");
        }
        return mention;
    }

    static void verifierMention(Administrateur connecte, String mention)
    {
        if (!connecte.isSuperAdmin() && !mentionCompte(connecte).equals(mention))
        {
            throw new IllegalArgumentException("Action non autorisée sur une autre mention.");
        }
    }

    static void verifierSuperAdmin(Administrateur connecte)
    {
        if (!connecte.isSuperAdmin())
        {
            throw new IllegalArgumentException(
                    "Action réservée au super administrateur.");
        }
    }
}
