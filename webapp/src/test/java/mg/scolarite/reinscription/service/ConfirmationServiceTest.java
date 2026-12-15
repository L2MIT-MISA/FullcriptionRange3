
package mg.scolarite.reinscription.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.sql.SQLException;
import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;

import mg.scolarite.reinscription.dao.ReinscriptionDao;
import mg.scolarite.reinscription.modele.Etudiant;
import mg.scolarite.reinscription.modele.Reinscription;

// Tests sans base de données : le DAO et la vérification du jury sont remplacés.
class ConfirmationServiceTest
{
    private static final String MATRICULE = "TEST2026A01";

    private static Etudiant etudiant(String niveau)
    {
        Etudiant e = new Etudiant();

        e.setMatricule(MATRICULE);
        e.setNiveau(niveau);
        return(e);
    }

    private static class VerificationFausse extends ReinscriptionService
    {
        private final String decision;

        VerificationFausse(String decision)
        {
            this.decision = decision;
        }

        @Override
        public Etudiant verifier(String saisie) throws ReinscriptionException
        {
            if ("EXCLU".equals(decision))
            {
                throw new ReinscriptionException("Le jury n'autorise pas la réinscription pour ce numéro.");
            }

            Etudiant e = new Etudiant();
            e.setMatricule(MATRICULE);
            e.setNom("RAKOTO");
            e.setPrenom("Jean");
            e.setAnnee("2025-2026");
            e.setDecision(decision);
            e.setNiveau("L1");

            return(e);
        }
    }

    private static class DaoFaux extends ReinscriptionDao
    {
        boolean panne;
        int appels;
        String dernierNiveau;

        @Override
        public Reinscription enregistrer(String matricule, String annee, String niveau) throws SQLException
        {
            appels++;
            dernierNiveau = niveau;
            if (panne)
            {
                throw new SQLException("panne");
            }
            return(new Reinscription("UAO0001-2026" + niveau, niveau, matricule, "RAKOTO", "Jean", annee, LocalDateTime.of(2026, 12, 13, 10, 0)));
        }
    }

    @Test
    void admisPasseAuNiveauSuivant() throws Exception
    {
        assertEquals("L2", ConfirmationService.niveauCible("L1", "ADMIS"));
        assertEquals("M1", ConfirmationService.niveauCible(" l3 ", "ADMIS"));
        assertEquals("M2", ConfirmationService.niveauCible("M1", "ADMIS"));
    }

    @Test
    void redoublantGardeSonNiveau() throws Exception
    {
        assertEquals("L3", ConfirmationService.niveauCible("L3", "REDOUBLANT"));
        assertEquals("M2", ConfirmationService.niveauCible("M2", "REDOUBLANT"));
    }

    @Test
    void niveauCibleRefuseLesCasInvalides()
    {
        assertThrows(ReinscriptionException.class, () -> ConfirmationService.niveauCible("M2", "ADMIS"));
        assertThrows(ReinscriptionException.class, () -> ConfirmationService.niveauCible("L1", "EXCLU"));
        assertThrows(ReinscriptionException.class, () -> ConfirmationService.niveauCible(null, "ADMIS"));
        assertThrows(ReinscriptionException.class, () -> ConfirmationService.niveauCible("D9", "ADMIS"));
    }

    @Test
    void confirmerEnregistreLeNiveauCalcule() throws Exception
    {
        DaoFaux dao = new DaoFaux();
        ConfirmationService service = new ConfirmationService(new VerificationFausse("ADMIS"), dao);

        Reinscription resultat = service.confirmer(etudiant("L1"));

        assertEquals("L2", dao.dernierNiveau);
        assertEquals("UAO0001-2026L2", resultat.getNumeroInscription());
    }

    @Test
    void confirmerRefuseUnEtudiantExclu()
    {
        DaoFaux dao = new DaoFaux();
        ConfirmationService service = new ConfirmationService(new VerificationFausse("EXCLU"), dao);

        assertThrows(ReinscriptionException.class, () -> service.confirmer(etudiant("L1")));
        assertEquals(0, dao.appels);
    }

    @Test
    void confirmerRefuseUnEtudiantAbsent()
    {
        DaoFaux dao = new DaoFaux();
        ConfirmationService service = new ConfirmationService(new VerificationFausse("ADMIS"), dao);

        assertThrows(ReinscriptionException.class, () -> service.confirmer(null));
        assertThrows(ReinscriptionException.class, () -> service.confirmer(new Etudiant()));
        assertEquals(0, dao.appels);
    }

    @Test
    void uneErreurSqlDevientUneReinscriptionExceptionAvecSaCause()
    {
        DaoFaux dao = new DaoFaux();
        dao.panne = true;
        ConfirmationService service = new ConfirmationService(new VerificationFausse("REDOUBLANT"), dao);

        ReinscriptionException erreur = assertThrows(ReinscriptionException.class, () -> service.confirmer(etudiant("L2")));

        assertNotNull(erreur.getCause());
    }
}
