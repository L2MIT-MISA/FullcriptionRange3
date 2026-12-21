<%@ page contentType="text/html; charset=UTF-8" 
    pageEncoding="UTF-8"
    import="mg.scolarite.reinscription.modele.Etudiant,
            mg.scolarite.reinscription.modele.Mention,
            mg.scolarite.reinscription.modele.Parcours"
%>

<!DOCTYPE html>
<html lang="fr">
    <head>
        <meta charset="UTF-8">
        <title>Fiche - Étudiant</title>
    </head>

    <body>
        <header>
            <a href="${pageContext.request.contextPath}/reinscription" class="retour">Retour</a>
            <h1>Vérification de vos informations d'identification</h1>
            
            <p>
                Vos information personnelles sont pré-remplies. Veuillez vérifier les informations suivantes avant de confirmer votre inscription :
                <br>
                <small>
                    * Champs obligatoires, (x) champs non-modifiables.
                </small>
            </p>
        </header>

        <main>
            <%
                Etudiant etudiant = (Etudiant) session.getAttribute( "etudiant" );
            %>

            <form method="post" action="${pageContext.request.contextPath}/reinscription/ficheEtudiant">
                <label for="matricule">
                    Ancien Matricule (x) :
                </label>
                <input type="text" name="matricule" value="<%= etudiant.getMatricule() %>" readonly>
                <br>

                <label for="nom">
                    Nom (x) :
                </label>
                <input type="text" name="nom" value="<%= etudiant.getNom() %>" readonly>
                <br>

                <label for="prenom">
                    Prénom (x) :
                </label>
                <input type="text" name="prenom" value="<%= etudiant.getPrenom() %>" readonly>
                <br>

                <label for="genre">
                    Genre (x) :
                </label>
                <select name="genre" disabled>
                    <option value="M" 
                        <%
                            if ( "M".equals( etudiant.getSexe() ) ) 
                            {
                                out.print( "selected" );
                            }
                        %>
                    >
                        Homme
                    </option>

                    <option value="F" 
                        <%
                            if ( "F".equals( etudiant.getSexe() ) ) 
                            {
                                out.print( "selected" );
                            }

                        %>
                    >
                        Femme
                    </option>
                </select>
                <input type="hidden" name="genre" value="<%= etudiant.getSexe() %>">
                <br>

                <label for="date_naissance">
                    Date de naissance (x) :
                </label>
                <input type="date" name="date_naissance" value="<%= etudiant.getDateNaissance() %>" readonly>
                <br>

                <label for="lieu_naissance">
                    Lieu de naissance (x) :
                </label>
                <input type="text" name="lieu_naissance" value="<%= etudiant.getLieuNaissance() %>" readonly>
                <br>

                <label for="cin">
                    CIN (x) :
                </label>
                <input type="text" name="cin" value="<%= etudiant.getCin() %>" readonly>
                <br>
                <small>
                    'null' si mineur.
                </small>

                <label for="email">
                    Email * :
                </label>
                <input type="email" name="email" value="<%= etudiant.getEmail() %>" required>
                <br>

                <label for="num_telephone">
                    Numéro de téléphone *:
                </label>
                <input type="tel" name="num_telephone" pattern="0(32|33|34|37|38)[0-9]{7}" value="<%= etudiant.getNumTel() %>" title="Entrez un numéro malgache valide" required>
                <br>

                <label for="adresse">
                    Adresse *:
                </label>
                <input type="text" name="adresse" value="<%= etudiant.getAdresse() %>" required>
                <br>

                <label for="mention">
                    Mention (x) :
                </label>
                <input type="text" name="mention" value="<%= etudiant.getMention().getNomMention() %>" readonly>
                <br>

                <label for="parcours">
                    Parcours * :
                </label>
                <select name="parcours"
                    <%
                        if ( etudiant.peutChangerParcours() == 1 )
                        {
                            out.print( "required" );
                        }
                        else
                        {
                            out.print( "disabled" );
                        }
                    %>
                >

                    <%
                        for ( Parcours parcours : etudiant.getMention().getParcoursParNiveau( etudiant.getNextNiveau() ) )
                        {
                            String nomParcours = parcours.getNomParcours();
                            out.print( "<option value=\"" + nomParcours + "\" " );
                            if ( nomParcours.equals( etudiant.getParcours().getNomParcours() ) )
                            {
                                out.print( "selected" );
                            }
                            out.print( ">" + nomParcours + "</option>" );
                        }
                    %>
                </select>
                <%
                    if ( etudiant.peutChangerParcours() == 0 )
                    {
                        out.print( "<input type=\"hidden\" name=\"parcours\" value=\"" + etudiant.getParcours().getNomParcours() + "\">" );
                    }
                %>
                <br>

                <label for="niveau">
                    Niveau (x) :
                </label>
                <input type="text" name="niveau" value="<%= etudiant.getNextNiveau() %>" readonly>
                <br>

                <label for="annee">
                    Année Universitaire (x) :
                </label>
                <input type="text" name="annee" readonly value="<%= etudiant.getNextAnnee() %>">
                <br>

                <label for="decision">
                    Décision (x) :
                </label>
                <input type="text" name="decision" value="<%= etudiant.getDecision() %>" readonly>
                <br>

                <input type="checkbox" name="confirmation" value="true" required>
                <label for="confirmation">
                    Je confirme que les informations ci-dessus sont correctes.
                </label>
                <br>

                <small>
                    Si des informations non-modifiables sont incorrectes, veuillez contacter 
                    <a href="mailto:admin@scolarite.univ">l'administrateur</a>.
                </small>
                <br>

                <button type="submit">Confirmer</button>
            </form>
        </main>
    </body>
</html>