<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Fiche de l’étudiant</title>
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
      <span class="badge inscription">Inscription</span>
      <h1>Fiche de l’étudiant</h1>
      <p class="m">Informations enregistrées dans la liste officielle.</p>
      <c:if test="${not empty flashErr}"><p class="note err"><c:out value="${flashErr}"/></p></c:if>
      <c:if test="${not empty etudiant}">
        <h2>État civil</h2>
        <dl class="detail-grid">
          <dt>Numéro d’inscription</dt><dd><strong><c:out value="${etudiant.numeroInscription}"/></strong></dd>
          <dt>Nom</dt><dd><c:out value="${etudiant.nom}"/></dd>
          <dt>Prénom</dt><dd><c:out value="${etudiant.prenom}"/></dd>
          <dt>Date de naissance</dt><dd><c:out value="${etudiant.dateNaissance}"/></dd>
          <dt>Lieu de naissance</dt><dd><c:out value="${etudiant.lieuNaissance}"/></dd>
          <dt>Nationalité</dt><dd><c:out value="${etudiant.nationalite}"/></dd>
          <dt>Sexe</dt><dd><c:out value="${etudiant.sexe}"/></dd>
        </dl>
        <h2>Scolarité</h2>
        <dl class="detail-grid">
          <dt>Niveau</dt><dd><c:out value="${etudiant.niveau}"/></dd>
          <dt>Mention</dt><dd><c:out value="${etudiant.mention}"/></dd>
          <dt>Parcours</dt><dd><c:out value="${etudiant.parcours}"/></dd>
          <dt>Année universitaire</dt><dd><c:out value="${etudiant.anneeUniv}"/></dd>
          <dt>Statut</dt><dd><span class="badge ok"><c:out value="${etudiant.statutInscription}"/></span></dd>
          <dt>Numéro du baccalauréat</dt><dd><c:out value="${etudiant.numeroBacc}"/></dd>
          <dt>Année du baccalauréat</dt><dd><c:out value="${etudiant.anneeBacc}"/></dd>
          <c:if test="${niveau == 'M1'}">
            <dt>Licence obtenue</dt><dd><c:out value="${etudiant.licence}"/></dd>
            <dt>Année de la licence</dt><dd><c:out value="${etudiant.anneeLicence}"/></dd>
          </c:if>
        </dl>
        <h2>Contact</h2>
        <dl class="detail-grid">
          <dt>Adresse</dt><dd><c:out value="${etudiant.adresse}"/></dd>
          <dt>CIN</dt><dd><c:out value="${etudiant.cin}"/></dd>
          <dt>E-mail</dt><dd><c:out value="${etudiant.email}"/></dd>
          <dt>Téléphone</dt><dd><c:out value="${etudiant.telephone}"/></dd>
        </dl>
        <div class="actions-row">
          <a class="btn primary" href="${pageContext.request.contextPath}/admin/inscrits?action=modifier&amp;niveau=${niveau}&amp;id=${etudiant.id}">Modifier</a>
          <a class="btn secondary" href="${pageContext.request.contextPath}/admin/inscrits?niveau=${niveau}">Retour à la liste</a>
        </div>
      </c:if>
    </section>
    <aside class="card recap">
      <h2>Fiche récapitulative</h2>
      <div class="recap-ligne"><span>Référence</span><span><c:out value="${etudiant.numeroInscription}"/></span></div>
      <div class="recap-ligne"><span>Démarche</span><span><span class="badge inscription">Inscription</span></span></div>
      <div class="recap-ligne"><span>Niveau</span><span><c:out value="${niveau}"/></span></div>
      <div class="recap-ligne"><span>Mention</span><span><c:out value="${etudiant.mention}"/></span></div>
      <div class="recap-ligne"><span>Statut</span><span><c:out value="${etudiant.statutInscription}"/></span></div>
      <div class="assistance">Toute modification doit être validée par la scolarité. Utilisez le bouton de retour pour revenir à la liste.</div>
    </aside>
  </div>
</main>
</body>
</html>
