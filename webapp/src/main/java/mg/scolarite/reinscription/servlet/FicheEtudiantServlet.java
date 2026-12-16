package mg.scolarite.reinscription.servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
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
        HttpSession session;
        Object enSession;

        session = request.getSession( false );
        enSession = session == null ? null : session.getAttribute( "etudiant" );
        if ( !( enSession instanceof Etudiant ) )
        {
            response.sendRedirect( request.getContextPath() + "/reinscription" );
            return;
        }
        session.setAttribute( "anneeReinscription", service.anneeSuivante( ( (Etudiant) enSession ).getAnnee() ) );
        response.sendRedirect( request.getContextPath() + "/reinscription/ficheEtudiant.jsp" );
    }

    @Override
    protected void doPost( HttpServletRequest request, HttpServletResponse response ) throws ServletException, IOException
    {
        response.sendRedirect( request.getContextPath() + "/reinscription/validation" );
    }
}
