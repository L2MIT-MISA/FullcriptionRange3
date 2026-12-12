package mg.scolarite.reinscription.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.Optional;

import org.junit.jupiter.api.Test;

import mg.scolarite.reinscription.dao.ReinscriptionDao;
import mg.scolarite.reinscription.modele.Reinscription;
import mg.scolarite.reinscription.modele.ResultatAnnuel;

// Tests sans base de données : le DAO et la vérification du jury sont remplacés.
class ConfirmationServiceTest
{
    private static final String MATRICULE = "TEST2026A01";

    private static Reinscription reinscription(String niveau)
    {
        return(new Reinscription("UAO0001-2026" + niveau, niveau, MATRICULE, "RAKOTO", "Jean", "2025-2026", LocalDateTime.of(2026, 12, 12, 10, 0)));
    }

    private static class VerificationFausse extends ReinscriptionService
    {
        private final boolean autorise;

        VerificationFausse(boolean autorise)
        {
            this.autorise = autorise;
        }

        @Override
        public ResultatAnnuel verifier(String saisie) throws ReinscriptionException
        {
            if (!autorise)
            {
                throw new ReinscriptionException("Le jury n'autorise pas la réinscription pour ce numéro.");
            }
            return(new ResultatAnnuel(MATRICULE, "RAKOTO", "Jean", "2025-2026", ResultatAnnuel.ADMIS));
        }
    }

    private static class DaoFaux extends ReinscriptionDao
    {
        Reinscription existante;
        boolean panne;
        int appelsEnregistrer;
        String dernierNiveau;
        String dernierNumero;

        @Override
        public Optional<Reinscription> trouver(String matricule, String annee) throws SQLException
        {
            if (panne)
            {
                throw new SQLException("panne");
            }
            return(Optional.ofNullable(existante));
        }

        @Override
        public Reinscription enregistrer(String matricule, String annee, String niveau, String numeroInscription) throws SQLException
        {
            appelsEnregistrer++;
            dernierNiveau = niveau;
            dernierNumero = numeroInscription;
            if (panne)
            {
                throw new SQLException("panne");
            }
            return(existante != null ? existante : reinscription(niveau));
        }
    }

    @Test
    void enregistrerNormaliseLeNumeroEtLeNiveau() throws Exception
    {
        DaoFaux dao = new DaoFaux();
        ConfirmationService service = new ConfirmationService(new VerificationFausse(true), dao);

        Reinscription resultat = service.enregistrer(MATRICULE, " uao0001-2026l2 ", " l2 ");

        assertEquals("L2", dao.dernierNiveau);
        assertEquals("UAO0001-2026L2", dao.dernierNumero);
        assertEquals("UAO0001-2026L2", resultat.getNumeroInscription());
    }

    @Test
    void enregistrerRefuseUnNumeroMalForme()
    {
        DaoFaux dao = new DaoFaux();
        ConfirmationService service = new ConfirmationService(new VerificationFausse(true), dao);

        assertThrows(ReinscriptionException.class, () -> service.enregistrer(MATRICULE, null, "L2"));
        assertThrows(ReinscriptionException.class, () -> service.enregistrer(MATRICULE, "", "L2"));
        assertThrows(ReinscriptionException.class, () -> service.enregistrer(MATRICULE, "UAO1-2026L2", "L2"));
        assertThrows(ReinscriptionException.class, () -> service.enregistrer(MATRICULE, "UAO0001-2026D9", "D9"));
        assertEquals(0, dao.appelsEnregistrer);
    }

    @Test
    void enregistrerRefuseUnNiveauIncoherentAvecLeNumero()
    {
        DaoFaux dao = new DaoFaux();
        ConfirmationService service = new ConfirmationService(new VerificationFausse(true), dao);

        assertThrows(ReinscriptionException.class, () -> service.enregistrer(MATRICULE, "UAO0001-2026L2", "L3"));
        assertThrows(ReinscriptionException.class, () -> service.enregistrer(MATRICULE, "UAO0001-2026L2", null));
        assertEquals(0, dao.appelsEnregistrer);
    }

    @Test
    void enregistrerRefuseUnEtudiantNonAutorise()
    {
        DaoFaux dao = new DaoFaux();
        ConfirmationService service = new ConfirmationService(new VerificationFausse(false), dao);

        assertThrows(ReinscriptionException.class, () -> service.enregistrer(MATRICULE, "UAO0001-2026L2", "L2"));
        assertEquals(0, dao.appelsEnregistrer);
    }

    @Test
    void enregistrerDeuxFoisRenvoieLaReinscriptionExistante() throws Exception
    {
        DaoFaux dao = new DaoFaux();
        dao.existante = reinscription("L2");
        ConfirmationService service = new ConfirmationService(new VerificationFausse(true), dao);

        Reinscription resultat = service.enregistrer(MATRICULE, "UAO0002-2026L2", "L2");

        assertEquals("UAO0001-2026L2", resultat.getNumeroInscription());
    }

    @Test
    void uneErreurSqlDevientUneReinscriptionExceptionAvecSaCause()
    {
        DaoFaux dao = new DaoFaux();
        dao.panne = true;
        ConfirmationService service = new ConfirmationService(new VerificationFausse(true), dao);

        ReinscriptionException erreur = assertThrows(ReinscriptionException.class, () -> service.enregistrer(MATRICULE, "UAO0001-2026L2", "L2"));

        assertNotNull(erreur.getCause());
    }

    @Test
    void consulterSansReinscriptionRenvoieVide() throws Exception
    {
        ConfirmationService service = new ConfirmationService(new VerificationFausse(true), new DaoFaux());

        assertFalse(service.consulter(MATRICULE).isPresent());
    }
}
