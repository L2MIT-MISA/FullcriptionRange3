package mg.scolarite.reinscription.servlet;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.Test;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import mg.scolarite.reinscription.modele.Etudiant;

// Teste uniquement la garde de session : sans dossier validé, aucun accès à la base.
class ConfirmationServletTest
{
    private static final String CONTEXTE = "/app";
    private static final String DEPOT_DOSSIER = "/app/reinscription/getDocument.jsp";

    private static class FauxServeur implements InvocationHandler
    {
        private final Map<String, Object> attributs = new HashMap<>();
        private boolean sessionExiste;
        private String redirection;

        @Override
        public Object invoke(Object objet, Method methode, Object[] arguments)
        {
            String nom;
            Class<?> type;

            nom = methode.getName();
            type = methode.getReturnType();
            if (nom.equals("getSession"))
            {
                return(sessionExiste ? creer(HttpSession.class) : null);
            }
            if (nom.equals("getContextPath"))
            {
                return(CONTEXTE);
            }
            if (nom.equals("getAttribute"))
            {
                return(attributs.get((String) arguments[0]));
            }
            if (nom.equals("sendRedirect"))
            {
                redirection = (String) arguments[0];
                return(null);
            }
            if (type == boolean.class)
            {
                return(false);
            }
            if (type == int.class)
            {
                return(0);
            }
            return(null);
        }

        private <T> T creer(Class<T> interfaceCible)
        {
            return(interfaceCible.cast(Proxy.newProxyInstance(
                    interfaceCible.getClassLoader(), new Class<?>[] { interfaceCible }, this)));
        }
    }

    private static String appeler(FauxServeur faux) throws Exception
    {
        ConfirmationServlet servlet;
        HttpServletRequest requete;
        HttpServletResponse reponse;

        servlet = new ConfirmationServlet();
        requete = faux.creer(HttpServletRequest.class);
        reponse = faux.creer(HttpServletResponse.class);
        servlet.doGet(requete, reponse);
        return(faux.redirection);
    }

    @Test
    void sansSessionRedirigeVersLeDepotDuDossier() throws Exception
    {
        FauxServeur faux;

        faux = new FauxServeur();
        assertEquals(DEPOT_DOSSIER, appeler(faux));
    }

    @Test
    void sessionSansEtudiantRedirige() throws Exception
    {
        FauxServeur faux;

        faux = new FauxServeur();
        faux.sessionExiste = true;
        faux.attributs.put("validation", Boolean.TRUE);
        assertEquals(DEPOT_DOSSIER, appeler(faux));
    }

    @Test
    void dossierNonValideRedirige() throws Exception
    {
        FauxServeur faux;

        faux = new FauxServeur();
        faux.sessionExiste = true;
        faux.attributs.put("etudiant", new Etudiant());
        assertEquals(DEPOT_DOSSIER, appeler(faux));
    }

    @Test
    void validationFausseRedirige() throws Exception
    {
        FauxServeur faux;

        faux = new FauxServeur();
        faux.sessionExiste = true;
        faux.attributs.put("etudiant", new Etudiant());
        faux.attributs.put("validation", Boolean.FALSE);
        assertEquals(DEPOT_DOSSIER, appeler(faux));
    }

    @Test
    void etudiantDeMauvaisTypeRedirige() throws Exception
    {
        FauxServeur faux;

        faux = new FauxServeur();
        faux.sessionExiste = true;
        faux.attributs.put("etudiant", "TEST2026A01");
        faux.attributs.put("validation", Boolean.TRUE);
        assertEquals(DEPOT_DOSSIER, appeler(faux));
    }
}
