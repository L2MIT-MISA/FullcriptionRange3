<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Identification – Faculté des Sciences</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600&family=Playfair+Display:wght@600;700&family=Plus+Jakarta+Sans:wght@500;600;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/matricule.css">
</head>
<body>
    <header class="entete">
        <div class="entete__marque">
            <img class="entete__logo" src="${pageContext.request.contextPath}/images/logo-fs.jpeg"
                 alt="Logo de la Faculté des Sciences">
            <div>
                <p class="entete__titre">Faculté des Sciences</p>
                <p class="entete__sous-titre">Université d'Antananarivo</p>
            </div>
        </div>
        <button class="entete__menu" type="button" aria-label="Ouvrir le menu">
            <span></span><span></span><span></span>
        </button>
    </header>

    <main class="page">
        <a class="retour" href="${pageContext.request.contextPath}/Admission.jsp">&#8249; Choix admission</a>

        <h1 class="page__titre">Identification</h1>

        <form class="formulaire" method="post"
              action="${pageContext.request.contextPath}/reinscription" novalidate>
            <label class="formulaire__label" for="matricule">
                Numéro d'inscription ${anneeResultat}
                <span class="formulaire__requis" aria-hidden="true">*</span>
            </label>
            <input class="formulaire__champ ${not empty erreur ? 'formulaire__champ--erreur' : ''}"
                   type="text" id="matricule" name="matricule" value="${saisie}"
                   maxlength="30" autocomplete="off" autocapitalize="characters"
                   spellcheck="false" autofocus required
                   aria-invalid="${not empty erreur}"
                   aria-describedby="${not empty erreur ? 'message-erreur' : ''}">

            <% if (request.getAttribute("erreur") != null) { %>
                <p class="formulaire__erreur" id="message-erreur" role="alert">${erreur}</p>
            <% } %>

            <button class="formulaire__bouton" type="submit">Continuer</button>
        </form>

        <p class="pied">Vérification sécurisée</p>
    </main>
</body>
</html>