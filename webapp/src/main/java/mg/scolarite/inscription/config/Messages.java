package mg.scolarite.inscription.config;

public final class Messages {
    private Messages() {}

    public static final String ERREUR_NIVEAU = "Choisissez votre niveau d’inscription : L1 ou M1.";
    public static final String ERREUR_BAC = "Numéro de baccalauréat invalide.";
    public static final String ERREUR_CANDIDATURE = "Aucune candidature trouvée pour ce numéro et ce niveau.";
    public static final String ERREUR_FILIERE = "Cette filière ne vous est pas autorisée.";
    public static final String ERREUR_DOSSIER = "Dossier introuvable.";
    public static final String ERREUR_SOUMIS = "Le dossier est déjà soumis : il n’est plus modifiable.";
    public static final String ERREUR_CHAMP = "Champ inconnu ou non modifiable.";
    public static final String ERREUR_FICHIER_ABSENT = "Choisissez un fichier.";
    public static final String ERREUR_FICHIER_VIDE = "Le fichier est vide.";
    public static final String ERREUR_FORMAT = "Format refusé : PDF, JPG ou PNG uniquement.";
    public static final String ERREUR_TAILLE = "Fichier trop volumineux : 5 Mo maximum.";
    public static final String ERREUR_PIECE = "Pièce inconnue.";
    public static final String ERREUR_CERTIFICATION = "Cochez la case de certification avant de soumettre.";
    public static final String ERREUR_COMPLETER = "Complétez d’abord : %s.";
    public static final String ERREUR_INCOMPLET = "Dossier incomplet : la soumission est impossible tant que les informations ne sont pas complètes et confirmées et que les pièces obligatoires ne sont pas déposées.";
    public static final String ERREUR_TECHNIQUE = "Une erreur technique est survenue. Vos données ne sont pas perdues : réessayez dans un instant.";
    public static final String ERREUR_SERVICE = "Service momentanément indisponible. Réessayez plus tard.";
    public static final String ERREUR_ACTION = "Action inconnue.";
    public static final String SESSION_EXPIREE = "Votre session a expiré. Rechargez la page puis renvoyez votre fichier.";
    public static final String OK_CONFIRMATION = "Vos informations sont confirmées.";
    public static final String OK_CORRECTION = "Votre demande de correction a été envoyée. Elle sera appliquée après validation.";
    public static final String OK_UPLOAD = "Pièce enregistrée dans votre espace. Elle sera vérifiée par la scolarité.";
    public static final String OK_SANS_CIN = "Votre choix concernant la CIN est enregistré.";
    public static final String OK_SOUMISSION = "Dossier soumis. Votre numéro d’inscription : %s.";

    public static final String ERREUR_REFERENCE_VIDE = "Saisissez le numéro de référence du versement bancaire.";
    public static final String ERREUR_REFERENCE = "Numéro de référence invalide.";
    public static final String ERREUR_REFERENCE_DOUBLE = "Ce numéro de référence est déjà enregistré.";
    public static final String ERREUR_MONTANT = "Le montant doit etre un nombre positif (2 decimales max).";
    public static final String ERREUR_DEJA_PAYE = "Le montant total des droits est déjà atteint.";
    public static final String OK_VERSEMENT = "Versement enregistré.";
    public static final String OK_SUPPRESSION_VERSEMENT = "Versement supprimé.";

    public static final String ERREUR_CORRECTION_ATTENTE = "Une demande de correction est déjà en attente pour ce champ.";

    public static String completer(String champ) {
        return String.format(ERREUR_COMPLETER, champ);
    }

    public static String soumission(String numero) {
        return String.format(OK_SOUMISSION, numero);
    }
}
