<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admissions — Scolarité</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/admission.css">
</head>
<body>
<main class="container">
    <header>
        <h1>Admissions universitaires</h1>
        <p>Choisissez l’étape correspondant à votre situation.</p>
    </header>

    <section class="choices" aria-label="Types d’admission">
        <a class="choice" href="<%= request.getContextPath() %>/Admission.jsp?phase=preinscription">
            <span class="number">1</span>
            <div>
                <h2>Préinscription</h2>
                <p>Pour débuter une nouvelle demande d’admission.</p>
            </div>
            <span class="action">Commencer →</span>
        </a>

        <a class="choice" href="<%= request.getContextPath() %>/Admission.jsp?phase=inscription">
            <span class="number">2</span>
            <div>
                <h2>Inscription</h2>
                <p>Pour finaliser une préinscription déjà acceptée.</p>
            </div>
            <span class="action">Continuer →</span>
        </a>

        <a class="choice" href="<%= request.getContextPath() %>/Admission.jsp?phase=reinscription">
            <span class="number">3</span>
            <div>
                <h2>Réinscription</h2>
                <p>Pour renouveler l’inscription d’un étudiant déjà connu.</p>
            </div>
            <span class="action">Renouveler →</span>
        </a>
    </section>

    <p><a href="<%= request.getContextPath() %>/admin/inscrits">Administration — liste officielle des inscrits</a></p>
</main>
</body>
</html>
