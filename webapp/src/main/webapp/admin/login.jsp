<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Connexion administration — Scolarité</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin-inscrits.css">
</head>
<body>
  <header class="topbar">
    <div class="container">
      <div class="brand"><span class="blason">F</span><span>Université d’Antananarivo<small>Faculté des Sciences — Portail d’admission</small></span></div>
      <div class="m">Espace administrateur · Liste officielle des inscrits</div>
    </div>
  </header>

<main class="container">
  <div class="grid-2">
    <section class="card">
      <span class="badge inscription">Administration</span>
      <h1>Administration des inscrits</h1>
      <p class="m">Connectez-vous pour consulter la liste officielle des étudiants inscrits en Licence 1 et Master 1.</p>
      <c:if test="${not empty erreur}"><p class="note err"><c:out value="${erreur}"/></p></c:if>
      <form method="post" action="${pageContext.request.contextPath}/admin/login">
        <input type="hidden" name="csrf" value="<c:out value='${csrf}'/>">
        <div class="champ">
          <label for="identifiant">Identifiant</label>
          <input id="identifiant" name="identifiant" required autocomplete="username">
        </div>
        <div class="champ">
          <label for="motDePasse">Mot de passe</label>
          <input id="motDePasse" name="motDePasse" type="password" required autocomplete="current-password">
        </div>
        <div class="actions-row">
          <button class="btn primary" type="submit">Se connecter</button>
          <a class="btn tertiary" href="${pageContext.request.contextPath}/Admission.jsp">Retour à l’accueil</a>
        </div>
      </form>
    </section>
    <aside class="card recap">
      <h2>Parcours d’accès</h2>
      <div class="stepper">
        <div class="step active"><span class="point">1</span> Connexion</div>
        <div class="step"><span class="point">2</span> Consultation</div>
        <div class="step"><span class="point">3</span> Traitement</div>
      </div>
      <div class="recap-ligne"><span>Démarche</span><span>Inscription</span></div>
      <div class="recap-ligne"><span>Niveau</span><span>L1 · M1</span></div>
      <div class="recap-ligne"><span>Identifiants de démonstration</span><span>admin / admin1234</span></div>
      <div class="assistance">Les données sont enregistrées dans la base officielle de la scolarité. En cas de difficulté, contactez le service de scolarité.</div>
    </aside>
  </div>
</main>
</body>
</html>
