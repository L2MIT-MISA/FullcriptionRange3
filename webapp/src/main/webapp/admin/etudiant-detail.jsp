<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Fiche étudiant — Scolarité</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admission.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin.css">
</head>
<body>
<main class="container">
    <header class="entete-admin">
        <div>
            <h1>Fiche de l’étudiant</h1>
            <p>Informations enregistrées dans la liste officielle.</p>
        </div>
        <div class="entete-actions">
            <a class="lien-secondaire" href="${pageContext.request.contextPath}/Admission.jsp">Accueil</a>
            <form method="post" action="${pageContext.request.contextPath}/admin/logout">
                <input type="hidden" name="csrf" value="${csrf}">
                <button type="submit" class="bouton bouton-secondaire">Se déconnecter</button>
            </form>
        </div>
    </header>

    <%@ include file="fragments/navigation.jsp" %>

    <c:if test="${not empty erreur}">
        <p class="erreur" role="alert"><c:out value="${erreur}"/></p>
    </c:if>

    <section class="carte carte-large">
        <c:if test="${not empty etudiant}">
            <h2>État civil</h2>
            <dl class="detail-grid">
                <c:if test="${source == 'reinscription'}">
                    <dt>Matricule</dt><dd><strong><c:out value="${etudiant.matricule}"/></strong></dd>
                </c:if>
                <c:if test="${source != 'reinscription'}">
                    <dt>Numéro d’inscription</dt><dd><strong><c:out value="${etudiant.numeroInscription}"/></strong></dd>
                </c:if>
                <dt>Nom</dt><dd><c:out value="${etudiant.nom}"/></dd>
                <dt>Prénom</dt><dd><c:out value="${etudiant.prenom}"/></dd>
                <dt>Date de naissance</dt><dd><c:out value="${etudiant.dateNaissance}"/></dd>
                <c:if test="${source != 'reinscription'}">
                    <dt>Sexe</dt><dd><c:out value="${etudiant.sexe}"/></dd>
                </c:if>
                <c:if test="${source == 'reinscription'}">
                    <dt>Lieu de naissance</dt><dd><c:out value="${etudiant.lieuNaissance}"/></dd>
                    <dt>Sexe</dt><dd><c:out value="${etudiant.sexe}"/></dd>
                </c:if>
            </dl>

            <h2>Scolarité</h2>
            <dl class="detail-grid">
                <c:choose>
                    <c:when test="${source == 'reinscription'}">
                        <dt>Niveau</dt><dd><c:out value="${etudiant.niveau}"/></dd>
                        <dt>Année</dt><dd><c:out value="${etudiant.annee}"/></dd>
                        <dt>Décision</dt><dd><c:out value="${etudiant.decision}"/></dd>
                    </c:when>
                    <c:otherwise>
                        <dt>Niveau</dt><dd><c:out value="${etudiant.niveau}"/></dd>
                        <dt>Mention</dt><dd><c:out value="${etudiant.mention}"/></dd>
                        <dt>Parcours</dt><dd><c:out value="${etudiant.parcours}"/></dd>
                        <dt>Année universitaire</dt><dd><c:out value="${etudiant.anneeUniv}"/></dd>
                        <dt>Statut</dt><dd><c:out value="${etudiant.statutInscription}"/></dd>
                        <dt>Numéro du baccalauréat</dt><dd><c:out value="${etudiant.numeroBacc}"/></dd>
                        <dt>Année du baccalauréat</dt><dd><c:out value="${etudiant.anneeBacc}"/></dd>
                        <c:if test="${niveau == 'M1'}">
                            <dt>Licence obtenue</dt><dd><c:out value="${etudiant.licence}"/></dd>
                            <dt>Année de la licence</dt><dd><c:out value="${etudiant.anneeLicence}"/></dd>
                        </c:if>
                    </c:otherwise>
                </c:choose>
            </dl>

            <h2>Contact</h2>
            <dl class="detail-grid">
                <dt>Adresse</dt><dd><c:out value="${etudiant.adresse}"/></dd>
                <dt>CIN</dt><dd><c:out value="${etudiant.cin}"/></dd>
                <dt>E-mail</dt><dd><c:out value="${etudiant.email}"/></dd>
                <dt>Téléphone</dt>
                <dd>
                    <c:choose>
                        <c:when test="${source == 'reinscription'}"><c:out value="${etudiant.numTelephone}"/></c:when>
                        <c:otherwise><c:out value="${etudiant.telephone}"/></c:otherwise>
                    </c:choose>
                </dd>
            </dl>

            <div class="actions-row actions">
                <c:choose>
                    <c:when test="${source == 'reinscription'}">
                        <a class="bouton bouton-secondaire"
                           href="${pageContext.request.contextPath}/admin/etudiants?source=reinscription">Retour à la liste</a>
                    </c:when>
                    <c:otherwise>
                        <a class="bouton bouton-secondaire"
                           href="${pageContext.request.contextPath}/admin/etudiants?source=inscription&amp;niveau=${niveau}">Retour à la liste</a>
                    </c:otherwise>
                </c:choose>
                <form method="post" action="${pageContext.request.contextPath}/admin/etudiants">
                    <input type="hidden" name="csrf" value="${csrf}">
                    <input type="hidden" name="action" value="supprimer">
                    <input type="hidden" name="source" value="${source}">
                    <c:if test="${source != 'reinscription'}">
                        <input type="hidden" name="niveau" value="${niveau}">
                    </c:if>
                    <input type="hidden" name="id" value="${etudiant.id}">
                    <button class="bouton-lien danger" type="submit">Supprimer l’étudiant</button>
                </form>
            </div>
        </c:if>
    </section>
</main>
</body>
</html>
