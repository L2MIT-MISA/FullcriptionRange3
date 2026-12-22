<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Réinitialiser les données fictives</title>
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
      <span class="badge err">Confirmation requise</span>
      <h1>Réinitialiser les données fictives</h1>
      <p class="note err">Cette action supprime définitivement tous les étudiants d’exemple identifiés par un numéro de baccalauréat commençant par « FICTIF- ». Les autres inscriptions ne sont pas touchées.</p>
      <div class="recap-ligne"><span>Exemples Licence 1</span><span><c:out value="${fictivesL1}"/></span></div>
      <div class="recap-ligne"><span>Exemples Master 1</span><span><c:out value="${fictivesM1}"/></span></div>
      <div class="recap-ligne"><span>Total à supprimer</span><span><strong><c:out value="${totalFictives}"/></strong></span></div>
      <div class="actions-row">
        <form method="post" action="${pageContext.request.contextPath}/admin/inscrits">
          <input type="hidden" name="csrf" value="<c:out value='${csrf}'/>">
          <input type="hidden" name="niveau" value="${niveau}">
          <input type="hidden" name="action" value="reinitialiser_confirmer">
          <button class="btn danger" type="submit">Supprimer les données fictives</button>
        </form>
        <a class="btn secondary" href="${pageContext.request.contextPath}/admin/inscrits?niveau=${niveau}">Annuler</a>
      </div>
    </section>
    <aside class="card recap">
      <h2>Fiche récapitulative</h2>
      <div class="recap-ligne"><span>Démarche</span><span><span class="badge inscription">Inscription</span></span></div>
      <div class="recap-ligne"><span>Niveau</span><span><c:out value="${niveau}"/></span></div>
      <div class="recap-ligne"><span>Portée</span><span>L1 et M1</span></div>
      <div class="assistance">Utilisez « Charger les exemples » depuis la liste pour régénérer un jeu de données de démonstration.</div>
    </aside>
  </div>
</main>
</body>
</html>
