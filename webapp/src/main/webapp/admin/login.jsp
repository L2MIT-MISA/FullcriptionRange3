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
        <p class="erreur" id="erreur-connexion" role="alert"><c:out value="${erreur}"/></p>

        <form method="post" action="${pageContext.request.contextPath}/admin/login">
            <input type="hidden" name="csrf" value="${csrf}">

            <div class="champ">
                <label for="identifiant">Identifiant</label>
                <input type="text" id="identifiant" name="identifiant"
                       value="<c:out value='${param.identifiant}'/>"
                       autocomplete="username" autocapitalize="off" spellcheck="false"
                       aria-invalid="${not empty erreur}"
                       aria-describedby="erreur-connexion" required autofocus>
            </div>

            <div class="champ champ-mdp">
                <label for="motDePasse">Mot de passe</label>
                <input type="password" id="motDePasse" name="motDePasse"
                       autocomplete="current-password"
                       aria-invalid="${not empty erreur}"
                       aria-describedby="erreur-connexion" required>
                <button type="button" class="reveler" id="revelerMotDePasse"
                        aria-controls="motDePasse" aria-pressed="false"
                        aria-label="Afficher le mot de passe">Afficher</button>
            </div>

            <button type="submit" class="bouton">Se connecter</button>
        </form>

        <p class="lien">
            <a href="${pageContext.request.contextPath}/Admission.jsp">Retour à l’accueil</a>
        </p>
    </section>
</main>
<script>
    (function () {
        var bouton = document.getElementById('revelerMotDePasse');
        var champ = document.getElementById('motDePasse');
        if (!bouton || !champ) {
            return;
        }
        bouton.addEventListener('click', function () {
            var visible = champ.type === 'text';
            champ.type = visible ? 'password' : 'text';
            bouton.textContent = visible ? 'Afficher' : 'Masquer';
            bouton.setAttribute('aria-pressed', String(!visible));
            bouton.setAttribute('aria-label',
                    visible ? 'Afficher le mot de passe' : 'Masquer le mot de passe');
            champ.focus();
        });
    }());
</script>
</body>
</html>
