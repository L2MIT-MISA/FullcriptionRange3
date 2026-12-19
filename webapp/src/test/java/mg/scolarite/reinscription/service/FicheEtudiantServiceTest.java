package mg.scolarite.reinscription.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FicheEtudiantServiceTest
{
    private final FicheEtudiantService service = new FicheEtudiantService();

    @Test
    void anneeSuivanteIncrementeLesDeuxBornes()
    {
        assertEquals("2026-2027", service.anneeSuivante("2025-2026"));
    }

    @Test
    void anneeSuivanteEstIdempotente()
    {
        String annee;

        annee = "2025-2026";
        assertEquals(service.anneeSuivante(annee), service.anneeSuivante(annee));
        assertEquals("2025-2026", annee);
    }

    @Test
    void anneeSuivanteToleraLesValeursInvalides()
    {
        assertEquals("", service.anneeSuivante(null));
        assertEquals("2025", service.anneeSuivante("2025"));
        assertEquals("abc-def", service.anneeSuivante("abc-def"));
    }
}
