package mg.scolarite.inscription.service;

import java.sql.SQLException;
import java.util.List;

import mg.scolarite.inscription.dao.EtudiantL1Dao;
import mg.scolarite.inscription.modele.Etudiant;

public class InscritL1Service implements ServiceInscrit
{
    private final EtudiantL1Dao dao;

    public InscritL1Service(EtudiantL1Dao dao)
    {
        this.dao = dao;
    }

    @Override
    public List<Etudiant> getAllInscrits() throws InscritException
    {
        try
        {
            return dao.getAllEtudiant();
        }
        catch (SQLException e)
        {
            throw new InscritException("Erreur lors de la récupération des étudiants L1.", e);
        }
    }

    @Override
    public List<Etudiant> getInscritByMention(String mention) throws InscritException
    {
        try
        {
            return dao.getAllEtudiantByMention(mention);
        }
        catch (SQLException e)
        {
            throw new InscritException("Erreur lors du filtrage par mention.", e);
        }
    }

    @Override
    public List<Etudiant> getInscritByParcours(String mention, String parcours) throws InscritException
    {
        try
        {
            return dao.getAllEtudiantByParcours(mention, parcours);
        }
        catch (SQLException e)
        {
            throw new InscritException("Erreur lors du filtrage par parcours.", e);
        }
    }

    @Override
    public List<Etudiant> getInscritByParcours(String parcours) throws InscritException
    {
        try
        {
            return dao.getAllEtudiantByParcours(parcours);
        }
        catch (SQLException e)
        {
            throw new InscritException("Erreur lors du filtrage par parcours.", e);
        }
    }

    @Override
    public List<Etudiant> getInscritByRecherche(String texte) throws InscritException
    {
        try
        {
            return dao.getAllEtudiantByRecherche(texte);
        }
        catch (SQLException e)
        {
            throw new InscritException("Erreur lors de la recherche.", e);
        }
    }

    @Override
    public Etudiant getInscritById(int id) throws InscritException
    {
        try
        {
            return dao.getEtudiantById(id);
        }
        catch (SQLException e)
        {
            throw new InscritException("Erreur lors de la lecture de l'étudiant.", e);
        }
    }

    @Override
    public List<String> getMentions() throws InscritException
    {
        try
        {
            return dao.getMentions();
        }
        catch (SQLException e)
        {
            throw new InscritException("Erreur lors de la lecture des mentions.", e);
        }
    }

    @Override
    public void ajouterInscrit(Etudiant etudiant) throws InscritException
    {
        if (etudiant == null)
        {
            throw new IllegalArgumentException("L'étudiant ne peut pas être nul.");
        }
        try
        {
            dao.ajouterEtudiant(etudiant);
        }
        catch (SQLException e)
        {
            throw new InscritException("Erreur lors de l'ajout de l'étudiant L1.", e);
        }
    }

    @Override
    public boolean modifierInscrit(Etudiant etudiant) throws InscritException
    {
        if (etudiant == null)
        {
            throw new IllegalArgumentException("L'etudiant ne peut pas etre nul.");
        }
        if (etudiant.getNumeroInscription() == null || etudiant.getNumeroInscription().isBlank())
        {
            throw new IllegalArgumentException("Le numero d'inscription est obligatoire.");
        }
        try
        {
            return dao.modifierEtudiant(etudiant);
        }
        catch (SQLException e)
        {
            throw new InscritException("Erreur lors de la modification de l'etudiant.", e);
        }
    }

    @Override
    public int compterDonneesFictives() throws InscritException
    {
        try
        {
            return dao.compterDonneesFictives();
        }
        catch (SQLException e)
        {
            throw new InscritException("Erreur lors du comptage des donnees fictives.", e);
        }
    }

    @Override
    public int supprimerDonneesFictives() throws InscritException
    {
        try
        {
            return dao.supprimerDonneesFictives();
        }
        catch (SQLException e)
        {
            throw new InscritException("Erreur lors de la suppression des donnees fictives.", e);
        }
    }

    @Override
    public int chargerDonneesExemple() throws InscritException
    {
        supprimerDonneesFictives();
        List<Etudiant> exemples = new java.util.ArrayList<>();
        exemples.add(exemple("RAKOTO", "Jean", "2007-05-12", "Antananarivo", "Masculin",
                "Informatique", "Genie logiciel", "FICTIF-L1-001", "2026", "Inscrit"));
        exemples.add(exemple("RASOA", "Marie", "2007-08-20", "Fianarantsoa", "Feminin",
                "Biologie", "Biochimie", "FICTIF-L1-002", "2026", "Inscrit"));
        exemples.add(exemple("RANAIVO", "Paul", "2006-11-03", "Toamasina", "Masculin",
                "Medecine", "Medecine generale", "FICTIF-L1-003", "2025", "En attente"));
        try
        {
            for (Etudiant etudiant : exemples)
            {
                dao.ajouterEtudiant(etudiant);
            }
        }
        catch (SQLException e)
        {
            throw new InscritException("Erreur lors du chargement des exemples.", e);
        }
        return exemples.size();
    }

    @Override
    public boolean supprimerInscrit(int id) throws InscritException
    {
        try
        {
            return dao.supprimerEtudiant(id);
        }
        catch (SQLException e)
        {
            throw new InscritException("Erreur lors de la suppression de l'étudiant.", e);
        }
    }
    private static Etudiant exemple(String nom, String prenom, String date, String lieu,
            String sexe, String mention, String parcours, String bacc, String anneeBacc,
            String statut)
    {
        Etudiant etudiant = new Etudiant();
        etudiant.setNom(nom);
        etudiant.setPrenom(prenom);
        etudiant.setDateNaissance(java.time.LocalDate.parse(date));
        etudiant.setLieuNaissance(lieu);
        etudiant.setNationalite("Malagasy");
        etudiant.setSexe(sexe);
        etudiant.setNiveau("L1");
        etudiant.setMention(mention);
        etudiant.setParcours(parcours);
        etudiant.setAnneeUniv("2026-2027");
        etudiant.setAdresse("Lot de demonstration");
        etudiant.setCin("FICTIF-CIN");
        etudiant.setEmail("exemple@example.com");
        etudiant.setTelephone("0300000000");
        etudiant.setNumeroBacc(bacc);
        etudiant.setAnneeBacc(Short.valueOf(anneeBacc));
        etudiant.setStatutInscription(statut);
        return etudiant;
    }

}
