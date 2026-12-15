package mg.scolarite.reinscription.servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import java.io.IOException;

import mg.scolarite.reinscription.modele.Etudiant;
import mg.scolarite.reinscription.service.FicheEtudiantService;

@WebServlet( "/reinscription/ficheEtudiant" )
public class FicheEtudiantServlet extends HttpServlet
{
    private FicheEtudiantService service = new FicheEtudiantService();

    @Override
    protected void doGet( HttpServletRequest request, HttpServletResponse response ) throws ServletException, IOException
    {
        // Vérifie si la session existe
        HttpSession session = request.getSession( false );
        if ( session == null )
        {
            RequestDispatcher requete = request.getRequestDispatcher( "/reinscription/matricule.jsp" );
            requete.forward( request, response );
            return;
        }
        
        // Vérifie si l'étudiant est présent dans la session
        Etudiant etudiant = (Etudiant) session.getAttribute( "etudiant" );
        if ( etudiant == null )
        {
            RequestDispatcher requete = request.getRequestDispatcher( "/reinscription/matricule.jsp" );
            requete.forward( request, response );
            return;
        }

        service.prepareFicheEtudiant( etudiant );
        session.setAttribute( "etudiant", etudiant );
        response.sendRedirect( request.getContextPath() + "/reinscription/ficheEtudiant.jsp" );
    }

    @Override
    protected void doPost( HttpServletRequest request, HttpServletResponse response ) throws ServletException, IOException
    {
        // Redirige vers la page de confirmation
        request.getRequestDispatcher( "/reinscription/validation" ).forward( request, response );
    }
}