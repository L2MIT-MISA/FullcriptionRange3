package mg.scolarite.commun.servlet;

import jakarta.servlet.http.HttpServletRequest;

import mg.scolarite.commun.filtre.AdminAuthFilter;
import mg.scolarite.commun.modele.Administrateur;

final class AdminServletSupport
{
    static final String MESSAGE_INDISPONIBLE =
            "Service indisponible. Vérifiez la configuration de la base.";

    private AdminServletSupport()
    {
    }

    static Administrateur connecte(HttpServletRequest requete)
    {
        return (Administrateur) requete.getSession()
                .getAttribute(AdminAuthFilter.SESSION_ADMIN);
    }
}
