<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Fiche étudiant — Administration</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin-inscrits.css">
</head>
<body>
<%@ include file="fragments/entete.jsp" %>
  <div class="page-head">
    <div><h1><c:out value="${etudiant.nom}"/> <c:out value="${etudiant.prenom}"/></h1>
      <p><c:out value="${etudiant.numeroInscription}"/> · ${niveau}</p></div>
    <div class="row-actions">
      <c:if test="${not empty etudiant}">
        <a class="btn" href="${pageContext.request.contextPath}/admin/inscrits?action=modifier&amp;niveau=${niveau}&amp;id=${etudiant.id}">Modifier</a>
      </c:if>
      <a class="btn" href="${pageContext.request.contextPath}/admin/inscrits?niveau=${niveau}">Retour</a>
    </div>
  </div>

  <c:if test="${not empty etudiant}">
    <div class="panel">
      <h2>État civil</h2>
      <dl class="details">
        <dt>Date de naissance</dt><dd><c:out value="${etudiant.dateNaissance}"/></dd>
        <dt>Lieu de naissance</dt><dd><c:out value="${etudiant.lieuNaissance}"/></dd>
        <dt>Nationalité</dt><dd><c:out value="${etudiant.nationalite}"/></dd>
        <dt>Sexe</dt><dd><c:out value="${etudiant.sexe}"/></dd>
        <dt>CIN</dt><dd><c:out value="${etudiant.cin}"/></dd>
      </dl>
    </div>
    <div class="panel">
      <h2>Inscription</h2>
      <dl class="details">
        <dt>Mention</dt><dd><c:out value="${etudiant.mention}"/></dd>
        <dt>Parcours</dt><dd><c:out value="${etudiant.parcours}"/></dd>
        <dt>Année universitaire</dt><dd><c:out value="${etudiant.anneeUniv}"/></dd>
        <dt>Statut</dt><dd><span class="badge ${etudiant.statutInscription == 'Inscrit' ? 'ok' : 'neu'}"><c:out value="${etudiant.statutInscription}"/></span></dd>
        <dt>N° baccalauréat</dt><dd><c:out value="${etudiant.numeroBacc}"/> <c:out value="${etudiant.anneeBacc}"/></dd>
        <c:if test="${niveau == 'M1'}"><dt>Licence</dt><dd><c:out value="${etudiant.licence}"/> <c:out value="${etudiant.anneeLicence}"/></dd></c:if>
        <dt>Adresse</dt><dd><c:out value="${etudiant.adresse}"/></dd>
        <dt>Contact</dt><dd><c:out value="${etudiant.email}"/> · <c:out value="${etudiant.telephone}"/></dd>
      </dl>
    </div>
  </c:if>
<%@ include file="fragments/pied.jsp" %>
</body>
</html>
