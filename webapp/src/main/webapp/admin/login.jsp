<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Connexion administration — Scolarité</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admission.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin.css">
</head>
<body>
<main class="container">
    <header>
        <h1>Administration</h1>
        <p>Connectez-vous avec votre compte administrateur.</p>
    </header>

    <section class="carte">
        <c:if test="${not empty erreur}">
            <p class="erreur" role="alert"><c:out value="${erreur}"/></p>
        </c:if>

        <form method="post" action="${pageContext.request.contextPath}/admin/login">
            <div class="champ">
                <label for="identifiant">Identifiant</label>
                <input type="text" id="identifiant" name="identifiant"
                       autocomplete="username" required autofocus>
            </div>

            <div class="champ">
                <label for="motDePasse">Mot de passe</label>
                <input type="password" id="motDePasse" name="motDePasse"
                       autocomplete="current-password" required>
            </div>

            <button type="submit" class="bouton">Se connecter</button>
        </form>

        <p class="lien">
            <a href="${pageContext.request.contextPath}/Admission.jsp">Retour à l’accueil</a>
        </p>
    </section>
</main>
</body>
</html>
