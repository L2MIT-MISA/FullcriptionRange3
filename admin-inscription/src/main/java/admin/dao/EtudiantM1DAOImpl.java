package admin.dao ;

import  admin.config.DatabaseConnection ;
import admin.model.Etudiant;

import java.sql.Connection ;
import java.sql.PreparedStatement ;
import java.sql.ResultSet ;
import java.sql.SQLException ;

import java.time.LocalDate;
import java.util.ArrayList ;
import java.util.List ;


public class EtudiantM1DAOImpl implements IEtudiantM1DAO
{
    private Connection connection ;

    public EtudiantM1DAOImpl() throws SQLException
    {
        this.connection = DatabaseConnection.getConnection();
    }

    public List<Etudiant> getAllEtudiant() throws SQLException 
    {
        List<Etudiant> etudiants = new ArrayList<>();

        String sql = "SELECT * FROM inscrits_m1 ORDER BY id" ;

        try(PreparedStatement ps = connection.prepareStatement(sql) ;
             ResultSet result = ps.executeQuery())
        {

            while(result.next())
            {
                Etudiant etudiant = new Etudiant(
                    result.getInt("id") ,
                    result.getString("numero_inscription") ,
                    result.getString("nom") ,
                    result.getString("prenom") ,
                    result.getObject("date_naissance" , LocalDate.class) ,
                    result.getString("lieu_naissance") ,
                    result.getString("nationalite") ,   
                    result.getString("sexe") ,
                    result.getString("niveau") ,
                    result.getString("mention") ,
                    result.getString("parcours") ,
                    result.getString("annee_univ") ,
                    result.getString("adresse") ,
                    result.getString("cin") ,
                    result.getString("email") ,
                    result.getString("telephone") ,
                    result.getString("numero_bacc") ,
                    result.getShort("annee_bacc") ,
                    result.getString("statut_inscription") ,
                    result.getString("licence") ,
                    result.getShort("annee_licence")
                ) ;

                etudiants.add(etudiant) ;
            }
            
        }

        return etudiants ;

    }

    public List<Etudiant> getAllEtudiantByMention(String mention) throws SQLException
    {
        List<Etudiant> etudiants = new ArrayList<>();

        String sql = "SELECT * FROM inscrits_m1 WHERE mention = ? ORDER BY id" ;

        try(PreparedStatement ps = connection.prepareStatement(sql))
        {
            ps.setString(1 , mention) ;

            try(ResultSet result = ps.executeQuery())
            {

                while(result.next())
                {
                    Etudiant etudiant = new Etudiant(
                        result.getInt("id") ,
                        result.getString("numero_inscription") ,
                        result.getString("nom") ,
                        result.getString("prenom") ,
                        result.getObject("date_naissance" , LocalDate.class) ,
                        result.getString("lieu_naissance") ,
                        result.getString("nationalite") ,   
                        result.getString("sexe") ,
                        result.getString("niveau") ,
                        result.getString("mention") ,
                        result.getString("parcours") ,
                        result.getString("annee_univ") ,
                        result.getString("adresse") ,
                        result.getString("cin") ,
                        result.getString("email") ,
                        result.getString("telephone") ,
                        result.getString("numero_bacc") ,
                        result.getShort("annee_bacc") ,
                        result.getString("statut_inscription") ,
                        result.getString("licence") ,
                        result.getShort("annee_licence")
                    ) ;

                    etudiants.add(etudiant) ;
                }

                return etudiants ;
            }
            
        }

    }

    public List<Etudiant> getAllEtudiantByParcours(String mention , String parcours) throws SQLException 
    {

        List<Etudiant> etudiants = new ArrayList<>();

        String sql = "SELECT * FROM inscrits_m1 WHERE mention = ? AND parcours = ? ORDER BY id" ;

        try(PreparedStatement ps = connection.prepareStatement(sql))
        {
            ps.setString(1 , mention) ;
            ps.setString(2 , parcours) ;

             try(ResultSet result = ps.executeQuery())
            {

                while(result.next())
                {
                    Etudiant etudiant = new Etudiant(
                        result.getInt("id") ,
                        result.getString("numero_inscription") ,
                        result.getString("nom") ,
                        result.getString("prenom") ,
                        result.getObject("date_naissance" , LocalDate.class) ,
                        result.getString("lieu_naissance") ,
                        result.getString("nationalite") ,   
                        result.getString("sexe") ,
                        result.getString("niveau") ,
                        result.getString("mention") ,
                        result.getString("parcours") ,
                        result.getString("annee_univ") ,
                        result.getString("adresse") ,
                        result.getString("cin") ,
                        result.getString("email") ,
                        result.getString("telephone") ,
                        result.getString("numero_bacc") ,
                        result.getShort("annee_bacc") ,
                        result.getString("statut_inscription") ,
                        result.getString("licence"),
                        result.getShort("annee_licence")
                    
                    ) ;

                    etudiants.add(etudiant) ;
                }

                return etudiants ;
                
            }
        }

    }


    public Etudiant rechercheParNom(String nom) throws SQLException 
    {
        return null ;
    }

    public void ajouterEtudiant(Etudiant etudiant) throws SQLException     
    {
        String sql = "INSERT INTO inscrits_m1 ("
                    + "nom, prenom, date_naissance, lieu_naissance , nationalite , sexe,"
                    + "mention, parcours, annee_univ,"
                    + "adresse, cin, email, telephone,"
                    + "numero_bacc, annee_bacc , licence , annee_licence)"
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)" ;

        try(PreparedStatement ps = connection.prepareStatement(sql))
        {
            ps.setString(1 , etudiant.getNom()) ;
            ps.setString(2 , etudiant.getPrenom()) ;
            ps.setObject(3 , etudiant.getDateNaissance()) ;
            ps.setString(4  , etudiant.getLieuNaissance());
            ps.setString(5 , etudiant.getNationalite()) ;
            ps.setString(6 , etudiant.getSexe()) ;
            ps.setString(7 , etudiant.getMention()) ;
            ps.setString(8 , etudiant.getParcours()) ;  
            ps.setString(9 , etudiant.getAnneeUniv()) ;
            ps.setString(10 , etudiant.getAdresse()) ;
            ps.setString(11 , etudiant.getCin()) ;
            ps.setString(12 , etudiant.getEmail()) ;
            ps.setString(13 , etudiant.getTelephone()) ;
            ps.setString(14 , etudiant.getNumeroBacc()) ;
            ps.setObject(15 , etudiant.getAnneeBacc() ,java.sql.Types.SMALLINT) ;
            ps.setString(16 , etudiant.getLicence()) ;
            ps.setObject(17 , etudiant.getAnneeLicence() ,java.sql.Types.SMALLINT) ;

            ps.executeUpdate() ;
        }
    

    }


    public boolean modifierEtudiant(Etudiant etudiant) throws SQLException
    {
        String sql = "UPDATE inscrits_m1 SET" 
                + " nom = ?,prenom = ?,date_naissance = ?,lieu_naissance = ?,"
                + "nationalite = ?,sexe = ?,mention = ?,parcours = ?,"
                + "annee_univ = ?,adresse = ?,cin = ?,email = ?,"
                + "telephone = ?,numero_bacc = ?,annee_bacc = ?,licence = ?,annee_licence = ?  "
                + "WHERE numero_inscription = ?" ;

        try(PreparedStatement ps = connection.prepareStatement(sql))
        {
            ps.setString(1 , etudiant.getNom()) ;
            ps.setString(2 , etudiant.getPrenom()) ;
            ps.setObject(3 , etudiant.getDateNaissance()) ;
            ps.setString(4 , etudiant.getLieuNaissance()) ;
            ps.setString(5 , etudiant.getNationalite()) ;
            ps.setString(6 , etudiant.getSexe()) ;
            ps.setString(7 , etudiant.getMention()) ;
            ps.setString(8 , etudiant.getParcours()) ;
            ps.setString(9 , etudiant.getAnneeUniv()) ;
            ps.setString(10 , etudiant.getAdresse()) ;
            ps.setString(11 , etudiant.getCin()) ;
            ps.setString(12 , etudiant.getEmail()) ;
            ps.setString(13 , etudiant.getTelephone()) ;
            ps.setString(14 , etudiant.getNumeroBacc()) ;
            ps.setObject(15 , etudiant.getAnneeBacc() , java.sql.Types.SMALLINT) ;
            ps.setString(16 , etudiant.getLicence()) ;
            ps.setObject(17 , etudiant.getAnneeLicence() , java.sql.Types.SMALLINT) ;
            ps.setString(18 , etudiant.getNumeroInscription()) ;

            int lineModifier = ps.executeUpdate() ;

            return lineModifier > 0 ;
        }

    }


    public boolean supprimerEtudiant(Etudiant etudiant) throws SQLException 
    {

        return false ;

    }
}