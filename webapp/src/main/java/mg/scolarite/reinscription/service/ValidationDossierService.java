package mg.scolarite.reinscription.service;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.*;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import net.sourceforge.tess4j.ITesseract;
import net.sourceforge.tess4j.Tesseract;

import java.sql.SQLException;
import jakarta.servlet.http.Part;
import mg.scolarite.reinscription.dao.EtudiantDao;
import mg.scolarite.reinscription.dao.ReinscriptionDao;
import mg.scolarite.reinscription.modele.Etudiant;
import mg.scolarite.reinscription.modele.Parcours;
import mg.scolarite.reinscription.service.ReinscriptionException;
import mg.scolarite.reinscription.dao.ReferenceBancaireDAO;

public class ValidationDossierService
{
    int TAILLE_MAX = 5 * 1024 * 1024;
    private String MESSAGE_SESSION_EXPIREE = "Votre session a expiré. Identifiez-vous de nouveau.";
    private String MESSAGE_ETUDIANT_INTROUVABLE = "Dossier étudiant introuvable. Contactez la scolarité.";
    private String MESSAGE_INDISPONIBLE = "Service momentanément indisponible. Réessayez dans quelques instants.";
    private String MESSAGE_TROP_GROS = "Fichier trop volumineux (5 Mo maximum par fichier).";
    private String dernierMessageErreur;
    private ReinscriptionService verification;
    private ReinscriptionDao reinscriptions;
    private ReferenceBancaireDAO reference;

    public ValidationDossierService()
    {
        this(new ReinscriptionService(), new ReinscriptionDao(), new ReferenceBancaireDAO());
    }

    public ValidationDossierService(ReinscriptionService verification, ReinscriptionDao reinscriptions, ReferenceBancaireDAO reference)
    {
        this.verification = verification;
        this.reinscriptions = reinscriptions;
        this.reference = reference;
    }
    
    public String getDernierMessageErreur()
    {
        return(dernierMessageErreur);
    }

    // Vérifie que l'étudiant peut déposer un dossier et renvoie sa fiche rechargée depuis la base.
    // Ordre : on s'arrête à la première cause de refus.
    public Etudiant verifierEligibilite(String matricule) throws ReinscriptionException
    {
        String normalise;
        Etudiant etudiant;

        if (matricule == null || matricule.isBlank())
        {
            throw new ReinscriptionException(MESSAGE_SESSION_EXPIREE);
        }
        normalise = verification.normaliser(matricule);

        // Décision du jury : ADMIS ou REDOUBLANT.
        etudiant=verification.verifier(normalise);
        if(etudiant==null)
        {
            throw new ReinscriptionException(MESSAGE_ETUDIANT_INTROUVABLE);
        }

        try
        {
            if(reinscriptions.trouver(normalise, ReinscriptionService.ANNEE_REINSCRIPTION).isPresent())
            {
                throw new ReinscriptionException("Vous êtes déjà réinscrit(e) pour l'année "+ ReinscriptionService.ANNEE_REINSCRIPTION + ".");
            }
        }
        catch(SQLException e)
        {
            throw new ReinscriptionException(MESSAGE_INDISPONIBLE, e);
        }
        return(etudiant);
    }
    
    public Boolean validerDossier(Etudiant etudiant, String parcours, Part pieceIdentite, Part photoIdentite, String referenceBancaire)
    {
        Boolean parcoursTrouve = false;
        String ref;
        String textePiece;
        String typePiece, typePhoto;
        if(etudiant == null)
        {
            dernierMessageErreur = MESSAGE_SESSION_EXPIREE;
            return(false);
        }
        if(parcours == null || parcours.isBlank())
        {
            dernierMessageErreur = "Parcours non definit.";
            return(false);
        }
        if(referenceBancaire == null || referenceBancaire.isBlank())
        {
            dernierMessageErreur = "Reference bancaire requis.";
            return(false);
        }
        if( pieceIdentite == null || pieceIdentite.getSize()==0)
        {
            dernierMessageErreur = "Piece d'identité requis.";
            return(false);
        }
        if( photoIdentite == null || photoIdentite.getSize()==0)
        {
            dernierMessageErreur = "Photo d'identité requis.";
            return(false);
        }
        
        if( pieceIdentite.getSize() > TAILLE_MAX || photoIdentite.getSize()> TAILLE_MAX)
        {
            dernierMessageErreur = MESSAGE_TROP_GROS;
            return(false);
        }

        ref=referenceBancaire.trim().toUpperCase();
        if( !ref.equals(referenceBancaire) || referenceBancaire.length()!=8)
        {
            dernierMessageErreur = "Code de reference invalide (8 caracteres, majuscules, sans espace)";
            return(false);
        }
        try
        {
            for(Parcours p : etudiant.getMention().getParcoursParNiveau(ConfirmationService.niveauCible(etudiant.getNiveau(), etudiant.getDecision())))
            {
                if (p.getNomParcours().equals(parcours))
                
                {
                    parcoursTrouve = true;
                    break;
                }
            }
            if(!parcoursTrouve)
            {
                dernierMessageErreur=" Parcours invalide pour votre mention et niveau ";
                return(false);
            }
        }
        catch (ReinscriptionException e)
        {
            dernierMessageErreur=e.getMessage();
            return(false);
        }

        typePiece = detecterTypeReel(pieceIdentite);
        typePhoto = detecterTypeReel(photoIdentite);

        if(typePiece==null || (!typePiece.equals("application/pdf") && !typePiece.equals("image/jpeg") && !typePiece.equals("image/png")))
        {
            dernierMessageErreur = "Type de fichier non reconnu pour la pièce d'identité.";
            return(false);
        }
        if(typePhoto==null || (!typePhoto.equals("image/jpeg") && !typePhoto.equals("image/png")))
        {
            dernierMessageErreur = "Type de fichier non reconnu pour la photo d'identité.";
            return(false);
        }

        Path tempPiece = Files.createTempFile("piece-", ".tmp");
        try(InputStream in = pieceIdentite.getInputStream())
        {
            Files.copy(in, tempPiece, StandardCopyOption.REPLACE_EXISTING);
        }

        textePiece = extraireTexte(tempPiece ,typePiece );

        if(tempPiece != null)
        {
            try
            {
                tempPiece.toFile().delete(); 
            } 
            catch(Exception ex)
            {

            }
        }

        if(!verifierCIN(textePiece, etudiant))
        {
            dernierMessageErreur = "La pièce d'identité est erronée ou ne correspond pas à vos informations";
            return(false);
        }



        if(!reference.verifierCode(referenceBancaire, etudiant))
        {
            dernierMessageErreur = "La reference bancaire est incorrecte ou deja utilisé";
            return(false);
        }
        if(!reference.consommerCode(referenceBancaire, etudiant))
        {
            dernierMessageErreur = "Veuillez verifier si vous etes deja inscrit , Erreur de mise à jour ou service momentanèment indisponible";
            return(false);
        }

        return(true);
    }

    private String detecterTypeReel(Part fichier) throws IOException
    {   
        try(InputStream is = fichier.getInputStream())
        {
            byte[] signature = new byte[8];
            int lus = is.read(signature);
            if(lus < 4)
            {
                return(null);
            }

            // PDF : %PDF-
            if (lus >= 5 && 
                signature[0] == 0x25 && signature[1] == 0x50 && 
                signature[2] == 0x44 && signature[3] == 0x46 && 
                signature[4] == 0x2D)
            {
                return("application/pdf");
            }
        
            // PNG : 89 50 4E 47 0D 0A 1A 0A
            if (lus >= 8 && 
                signature[0] == (byte)0x89 && signature[1] == 0x50 && 
                signature[2] == 0x4E && signature[3] == 0x47 && 
                signature[4] == 0x0D && signature[5] == 0x0A && 
                signature[6] == 0x1A && signature[7] == 0x0A) 
            {
                return("image/png");
            }
        
            // JPEG : FF D8 FF
            if (lus >= 3 && 
                signature[0] == (byte)0xFF && signature[1] == (byte)0xD8 && 
                signature[2] == (byte)0xFF) 
            {
                return("image/jpeg");
            }
        }
        return(null);
    }

    private String extraireTexte(Path fichier, String typeReel)
    {
        if(typeReel.contains("pdf"))
        {
            // PDFBox : extraction de texte natif
            try(PDDocument doc = Loader.LoadPDF(fichier.toFile()))
            {
                PDFTextStripper stripper = new PDFTextStripper();
                String texte = stripper.getText(doc);
                if(texte == null || texte.trim().isEmpty())
                {
                    // Scan sans texte : OCR nécessaire
                    return(ocr(fichier));
                }
                return(texte);
            }
        }
        else
        {
            // Image : OCR direct
            return(ocr(fichier));
        }
    }

    private String ocr(Path fichier)
    {
        ITesseract instance = new Tesseract();
        if(System.getenv("TESSDATA_PREFIX") !=null )
        {
            instance.setDatapath(System.getenv("TESSDATA_PREFIX"));
        }
        else
        {
            instance.setDatapath("/usr/share/tesseract-ocr/5/tessdata");
        }
        
        instance.setLanguage("fra");
        return(instance.doOCR(fichier.toFile()));
    }

    private boolean verifierCIN(String texte, Etudiant etudiant)
    {
        //dans document
        if(texte ==null)
        {
            return(false);
        }
        if(etudiant.getCin() != null && !etudiant.getCin().isBlank())
        {
            String cin = etudiant.getCin();
            if(texte.replaceAll("\\s+", "").contains(cin))
            {
                return(true);
            }
            else
            {
                return(false);
            }
        }
        //sinon verifier le nom
        else
        {
            return(texte.replaceAll("\\s+", "").toUpperCase().contains(etudiant.getNom().replaceAll("\\s+", "").toUpperCase()) && texte.replaceAll("\\s+", "").toUpperCase().contains(etudiant.getPrenom().replaceAll("\\s+", "").toUpperCase()) );
        }

    }
}
