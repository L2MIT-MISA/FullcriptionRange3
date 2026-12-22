// ADAPTEZ ce package au package réel de votre projet.
package mg.scolarite.preinscription.servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;


import mg.scolarite.commun.service.CampagneService;
import mg.scolarite.preinscription.dao.FormationDao;
import mg.scolarite.preinscription.modele.Formation;
import java.sql.SQLException;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

@WebServlet(urlPatterns = {"/preinscription", "/preinscription/soumettre"}) 
@MultipartConfig 


public class FormulairePreinscriptionServlet extends HttpServlet {

    private static final String MESSAGE_CLOTURE =
            "La période de préinscription est clôturée.";
    private static final DateTimeFormatter FORMAT_AFFICHAGE =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private FormationDao formationDao = new FormationDao();
    private CampagneService campagneService = new CampagneService();
    

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
    
        try {

            List<Formation> formations = formationDao.listerActives();   // nom de VOTRE méthode
            request.setAttribute("formations", formations);

            Optional<OffsetDateTime> limite = campagneService.dateLimitePreinscription();
            if (limite.isPresent())
            {
                request.setAttribute("dateLimitePreinscription",
                        limite.get().atZoneSameInstant(ZoneId.systemDefault())
                                .format(FORMAT_AFFICHAGE));
            }
            if (!CampagneService.estOuverte(limite, OffsetDateTime.now()))
            {
                request.setAttribute("erreur", MESSAGE_CLOTURE);
            }

        } catch (SQLException e) 
        {
            throw new ServletException("Impossible de charger les formations", e);
        }

        request.getRequestDispatcher("/preinscription/FormulairePreinscription.jsp").forward(request, response);
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try
        {
            if (!campagneService.estPreinscriptionOuverte())
            {
                request.setAttribute("erreur", MESSAGE_CLOTURE);
                doGet(request, response);
                return;
            }
        }
        catch (SQLException e)
        {
            throw new ServletException(
                    "Impossible de vérifier la période de préinscription", e);
        }

        
        String nom = request.getParameter("nom");
        String prenom = request.getParameter("prenom");
        String sexe = request.getParameter("sexe");
        String nationalite = request.getParameter("nationalite");
        String dateNaissance = request.getParameter("dateNaissance");
        String lieuNaissance = request.getParameter("lieuNaissance");
        String telephone = request.getParameter("telephone");
        String email = request.getParameter("email");
        String adresse = request.getParameter("adresse");


        String serie = request.getParameter("serie");
        String numeroBac = request.getParameter("numeroBac");
        String mentionBac = request.getParameter("mentionBac");
        String anneeObtention = request.getParameter("anneeObtention");


        String formationId = request.getParameter("formationId");



        Part pieceCin = request.getPart("piece_CIN");
        Part pieceActeNaissance = request.getPart("piece_ACTE_NAISSANCE");
        Part pieceReleveNotes = request.getPart("piece_RELEVE_NOTES");

        
        String referenceBanque = request.getParameter("referenceBanque");
        String montant = request.getParameter("montant");
        String datePaiement = request.getParameter("datePaiement");

        // =====================================================================
        // Étape 6 : Vérification
        //   certification -> "oui"   (présent seulement si la case est cochée,
        //                              null sinon)
        //==
        String certification = request.getParameter("certification");

        // À partir d'ici : validation, enregistrement en base, sauvegarde des
        // fichiers, etc. — à écrire selon vos besoins. Pour l'instant on se
        // contente de renvoyer vers une page de confirmation.
        request.getRequestDispatcher("/preinscription/ConfirmationIdentite.jsp").forward(request, response);
    }
}