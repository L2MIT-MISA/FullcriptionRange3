package mg.scolarite.inscription.service;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.sql.SQLException;
import java.util.List;

import org.junit.jupiter.api.Test;

import mg.scolarite.inscription.dao.EtudiantM1Dao;
import mg.scolarite.inscription.modele.Etudiant;

class InscritM1ServiceTest
{
    private final EtudiantM1Dao dao = mock(EtudiantM1Dao.class);
    private final InscritM1Service service = new InscritM1Service(dao);

    
    @Test
    void getAllInscritsDelegueAuDao() throws Exception
    {
        Etudiant etudiant = new Etudiant();
        when(dao.getAllEtudiant()).thenReturn(List.of(etudiant));

        assertEquals(List.of(etudiant), service.getAllInscrits());
        verify(dao).getAllEtudiant();
    }

    
    @Test
    void getInscritByParcoursUtiliseMentionEtParcours() throws Exception
    {
        when(dao.getAllEtudiantByParcours("Informatique", "IA et Data"))
                .thenReturn(List.of(new Etudiant(), new Etudiant()));

        assertEquals(2, service.getInscritByParcours("Informatique", "IA et Data").size());
    }

    
    @Test
    void sqlExceptionConvertieEnInscritException() throws Exception
    {
        when(dao.getMentions()).thenThrow(new SQLException("base indisponible"));

        assertThrows(InscritException.class, () -> service.getMentions());
    }

    
    @Test
    void ajouterInscritAppelleLeDao() throws Exception
    {
        Etudiant etudiant = new Etudiant();
        etudiant.setNom("TEST");

        service.ajouterInscrit(etudiant);

        verify(dao).ajouterEtudiant(etudiant);
    }

    
    @Test
    void lectureParIdentifiant() throws Exception
    {
        Etudiant etudiant = new Etudiant();
        when(dao.getEtudiantById(9)).thenReturn(etudiant);

        assertTrue(etudiant == service.getInscritById(9));
    }

    @Test
    void modifierInscritDelegueAuDao() throws Exception
    {
        Etudiant etudiant = new Etudiant();
        etudiant.setNumeroInscription("UAO0001-2027M1");
        when(dao.modifierEtudiant(etudiant)).thenReturn(true);

        assertTrue(service.modifierInscrit(etudiant));
        verify(dao).modifierEtudiant(etudiant);
    }

    @Test
    void modifierInscritSansNumeroEstRefuse()
    {
        assertThrows(IllegalArgumentException.class, () -> service.modifierInscrit(new Etudiant()));
    }

    @Test
    void compterDonneesFictivesDelegueAuDao() throws Exception
    {
        when(dao.compterDonneesFictives()).thenReturn(2);

        assertEquals(2, service.compterDonneesFictives());
        verify(dao).compterDonneesFictives();
    }

    @Test
    void supprimerDonneesFictivesDelegueAuDao() throws Exception
    {
        when(dao.supprimerDonneesFictives()).thenReturn(2);

        assertEquals(2, service.supprimerDonneesFictives());
        verify(dao).supprimerDonneesFictives();
    }

    @Test
    void chargerDonneesExempleRemplaceLesFictives() throws Exception
    {
        when(dao.supprimerDonneesFictives()).thenReturn(0);

        assertEquals(2, service.chargerDonneesExemple());
        verify(dao).supprimerDonneesFictives();
        verify(dao, times(2)).ajouterEtudiant(any(Etudiant.class));
    }

    @Test
    void rechercheDelegueAuDao() throws Exception
    {
        when(dao.getAllEtudiantByRecherche("RAKOTO")).thenReturn(List.of(new Etudiant()));

        assertEquals(1, service.getInscritByRecherche("RAKOTO").size());
        verify(dao).getAllEtudiantByRecherche("RAKOTO");
    }
}
