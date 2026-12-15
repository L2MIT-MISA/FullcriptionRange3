<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><c:out value="${titrePage}"/> — Scolarité</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admission.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin.css">
</head>
<body>
<main class="container">
    <header class="entete-admin">
        <div>
            <h1><c:out value="${titrePage}"/></h1>
            <p><c:out value="${descriptionPage}"/></p>
        </div>
        <div class="entete-actions">
            <a class="lien-secondaire" href="${pageContext.request.contextPath}/Admission.jsp">Accueil</a>
            <form method="post" action="${pageContext.request.contextPath}/admin/logout">
                <input type="hidden" name="csrf" value="${csrf}">
                <button type="submit" class="bouton bouton-secondaire">Se déconnecter</button>
            </form>
        </div>
    </header>

    <nav class="navigation-admin" aria-label="Navigation administrateur">
        <a class="lien-secondaire" href="${pageContext.request.contextPath}/admin/liste-admis">Étudiants autorisés</a>
        <a class="lien-secondaire" href="${pageContext.request.contextPath}/admin/etudiants">Étudiants</a>
        <c:if test="${sessionScope.admin.superAdmin}">
            <a class="lien-secondaire" href="${pageContext.request.contextPath}/admin/admins">Comptes</a>
            <a class="lien-secondaire" href="${pageContext.request.contextPath}/admin/parametres">Paramètres</a>
        </c:if>
    </nav>
