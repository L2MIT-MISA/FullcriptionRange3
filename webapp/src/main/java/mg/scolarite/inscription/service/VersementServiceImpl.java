package mg.scolarite.inscription.service;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

import mg.scolarite.inscription.config.Messages;
import mg.scolarite.inscription.config.ReglesMetier;
import mg.scolarite.inscription.dao.VersementDao;
import mg.scolarite.inscription.modele.Dossier;
import mg.scolarite.inscription.modele.Versement;

public class VersementServiceImpl implements VersementService
{
    private final VersementDao versementDao;

    public VersementServiceImpl(VersementDao versementDao)
    {
        this.versementDao = versementDao;
    }

    @Override
    public List<Versement> versements(Dossier dossier) throws SQLException
    {
        return versementDao.lister(dossier.getNiveau(), dossier.getId());
    }

    @Override
    public void ajouter(Dossier dossier, String reference, String montantBrut) throws SQLException
    {
        if(dossier.isSoumis()) throw new IllegalArgumentException(Messages.ERREUR_SOUMIS);

        String ref = "";
        if(reference != null)
        {
            ref = reference.trim().toUpperCase();
        }

        if(ref.isEmpty()) throw new IllegalArgumentException(Messages.ERREUR_REFERENCE_VIDE);
        if(!ReglesMetier.REFERENCE_BANQUE.matcher(ref).matches())
        {
            throw new IllegalArgumentException(Messages.ERREUR_REFERENCE);
        }

        if(versementDao.referenceExiste(dossier.getNiveau(), dossier.getId(), ref))
        {
            throw new IllegalArgumentException(Messages.ERREUR_REFERENCE_DOUBLE);
        }

        String texte = "";
        if(montantBrut != null)
        {
            texte = montantBrut.trim().replace(',', '.');
        }
        if(texte.isEmpty()) throw new IllegalArgumentException(Messages.ERREUR_MONTANT);

        BigDecimal montant;
        try
        {
            montant = new BigDecimal(texte);
        }
        catch(NumberFormatException e)
        {
            throw new IllegalArgumentException(Messages.ERREUR_MONTANT);
        }
        if (montant.compareTo(BigDecimal.ZERO) <= 0 || montant.scale() > 2
            || montant.compareTo(new BigDecimal("9999999999.99")) > 0) 
            {
                throw new IllegalArgumentException(Messages.ERREUR_MONTANT);
            }
        
        if(termine(versements(dossier)))
        {
            throw new IllegalArgumentException(Messages.ERREUR_DEJA_PAYE);
        }

        versementDao.ajouter(dossier.getNiveau(), dossier.getId(), ref, montant);
    }

    @Override
    public void supprimer(Dossier dossier, long id) throws SQLException 
    {
        if (dossier.isSoumis()) throw new IllegalArgumentException(Messages.ERREUR_SOUMIS);
        versementDao.supprimer(dossier.getNiveau(), dossier.getId(), id);
    }

    @Override
    public BigDecimal total(List<Versement> versements) 
    {
        BigDecimal total = BigDecimal.ZERO;
        for (int i=0 ; i<versements.size() ; i++)
        {
            Versement versement = versements.get(i);
            total = total.add(versement.getMontant());
        }
        return total;
    }

    @Override
    public boolean termine(List<Versement> versements) 
    {
        return total(versements).compareTo(ReglesMetier.MONTANT_DROITS_INSCRIPTION) >= 0;
    }

}