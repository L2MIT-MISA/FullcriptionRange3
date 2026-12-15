<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Confirmation de réinscription — Portail d'Admission Universitaire</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600&family=Playfair+Display:wght@600;700&family=Plus+Jakarta+Sans:wght@500;600;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/charte.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/confirmation.css">
</head>
<body>
    <div class="top-accent-bar"></div>

    <header class="navbar">
        <a href="${pageContext.request.contextPath}/Admission.jsp" class="brand">
            <div class="brand-crest" aria-hidden="true">U</div>
            <div>
                <span class="brand-title">Portail Universitaire</span>
                <span class="brand-subtitle">Direction de la Scolarité</span>
            </div>
        </a>
    </header>

    <main class="page-container page-etroite">
        <section class="form-card">
            <div class="card-header">
                <div class="badge-parcours"><span class="badge-dot"></span>Parcours : Réinscription</div>
                <c:choose>
                    <c:when test="${not empty reinscription}">
                        <h1>Réinscription confirmée</h1>
                        <p class="subtitle">Votre dossier est validé et votre réinscription est enregistrée.</p>
                    </c:when>
                    <c:otherwise>
                        <h1>Confirmation</h1>
                    </c:otherwise>
                </c:choose>
            </div>

            <div class="card-body">
                <c:if test="${not empty erreur}">
                    <p class="alert-error" role="alert"><c:out value="${erreur}"/></p>
                </c:if>

                <c:choose>
                    <c:when test="${not empty reinscription}">
                        <section class="numero-bloc" aria-label="Numéro d'inscription">
                            <p class="numero-bloc__etiquette">Votre nouveau numéro d'inscription</p>
                            <p class="numero-bloc__valeur"><c:out value="${reinscription.numeroInscription}"/></p>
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
                        <a class="btn btn-primary" href="${pageContext.request.contextPath}/Admission.jsp">Retour à l'accueil</a>
                    </c:when>

                    <c:otherwise>
                        <a class="btn btn-primary" href="${pageContext.request.contextPath}/reinscription">Retour à l'identification</a>
                    </c:otherwise>
                </c:choose>
            </div>
        </section>
    </main>
</body>
</html>
