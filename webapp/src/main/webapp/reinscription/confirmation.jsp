<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Confirmation – Faculté des Sciences</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/matricule.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/confirmation.css">
</head>
<body>
    <header class="entete">
        <div class="entete__marque">
            <img class="entete__logo" src="${pageContext.request.contextPath}/images/logo-fs.jpeg"
                 alt="Logo de la Faculté des Sciences">
            <div>
                <h1 class="entete__titre">Faculté des Sciences</h1>
                <p class="entete__sous-titre">Université d'Antananarivo</p>
            </div>
        </div>
    </header>

    <main class="page">
        <c:if test="${not empty erreur}">
            <p class="formulaire__erreur" role="alert"><c:out value="${erreur}"/></p>
        </c:if>

        <c:choose>
            <c:when test="${not empty reinscription}">
                <h2 class="page__titre">Réinscription confirmée</h2>
                <section class="carte" aria-label="Numéro d'inscription">
                    <p class="carte__etiquette">Votre nouveau numéro d'inscription</p>
                    <p class="carte__numero"><c:out value="${reinscription.numeroInscription}"/></p>
                </section>
                <dl class="details">
                    <dt>Étudiant</dt>
                    <dd><c:out value="${reinscription.nom}"/> <c:out value="${reinscription.prenom}"/></dd>
                    <dt>Matricule</dt>
                    <dd><c:out value="${reinscription.matricule}"/></dd>
                    <dt>Niveau</dt>
                    <dd><c:out value="${reinscription.niveau}"/></dd>
                    <dt>Année universitaire</dt>
                    <dd><c:out value="${reinscription.annee}"/></dd>
                    <dt>Enregistrée le</dt>
                    <dd><c:out value="${reinscription.dateFormatee}"/></dd>
                </dl>
                <p class="pied">Conservez ce numéro : il vous sera demandé à la scolarité.</p>
                <a class="retour" href="${pageContext.request.contextPath}/Admission.jsp">&#8249; Retour à l'accueil</a>
            </c:when>

            <c:otherwise>
                <h2 class="page__titre">Confirmation</h2>
                <a class="retour" href="${pageContext.request.contextPath}/reinscription">&#8249; Retour à l'identification</a>
            </c:otherwise>
        </c:choose>
    </main>
</body>
</html>
