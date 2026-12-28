<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admissions — Portail d'Admission Universitaire</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600&family=Playfair+Display:wght@600;700&family=Plus+Jakarta+Sans:wght@500;600;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/charte.css">
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/accueil.css">
</head>
<body>
    <div class="top-accent-bar"></div>

    <header class="navbar">
        <a href="<%= request.getContextPath() %>/Admission.jsp" class="brand">
            <div class="brand-crest" aria-hidden="true">U</div>
            <div>
                <span class="brand-title">Portail Universitaire</span>
                <span class="brand-subtitle">Direction de la Scolarité</span>
            </div>
        </a>
    </header>

    <main class="page-container">
        <header class="intro">
            <h1>Admissions universitaires</h1>
            <p class="subtitle">Choisissez l'étape qui correspond à votre situation.</p>
        </header>

        <nav class="parcours-grille" aria-label="Parcours d'admission">
            <a class="parcours-carte" data-parcours="preinscription" href="<%= request.getContextPath() %>/preinscription">
                <span class="badge-parcours"><span class="badge-dot"></span>Étape 1</span>
                <h2>Préinscription</h2>
                <p>Nouveaux bacheliers et candidats : déposez votre demande d'admission.</p>
                <span class="parcours-action">Commencer →</span>
            </a>

            <a class="parcours-carte" data-parcours="inscription" href="<%= request.getContextPath() %>/inscription/connexion">
                <span class="badge-parcours"><span class="badge-dot"></span>Étape 2</span>
                <h2>Inscription</h2>
                <p>Candidats déclarés admis : finalisez votre dossier d'inscription.</p>
                <span class="parcours-action">Continuer →</span>
            </a>

            <a class="parcours-carte" data-parcours="reinscription" href="<%= request.getContextPath() %>/reinscription">
                <span class="badge-parcours"><span class="badge-dot"></span>Étape 3</span>
                <h2>Réinscription</h2>
                <p>Étudiants déjà immatriculés : renouvelez votre inscription.</p>
                <span class="parcours-action">Renouveler →</span>
            </a>
        </nav>
    </main>
</body>
</html>
