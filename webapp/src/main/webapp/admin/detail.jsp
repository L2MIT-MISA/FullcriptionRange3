<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Détail de l'étudiant</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/admission.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin-inscrits.css">
</head>
<body>
<main class="container">
  
  <header>
    <h1>Détail de l'étudiant</h1>
    <p>Informations enregistrées dans la liste officielle.</p>
  </header>
  
  <c:if test="${not empty flashErr}"><p role="alert"><c:out value="${flashErr}"/></p></c:if>
  
  <c:if test="${not empty etudiant}">
    
    <section class="carte">
    
    <dl>
      <dt>Numéro d'inscription</dt><dd><c:out value="${etudiant.numeroInscription}"/></dd>
      <dt>Nom</dt><dd><c:out value="${etudiant.nom}"/></dd>
      <dt>Prénom</dt><dd><c:out value="${etudiant.prenom}"/></dd>
      <dt>Date de naissance</dt><dd><c:out value="${etudiant.dateNaissance}"/></dd>
      <dt>Lieu de naissance</dt><dd><c:out value="${etudiant.lieuNaissance}"/></dd>
      <dt>Nationalité</dt><dd><c:out value="${etudiant.nationalite}"/></dd>
      <dt>Sexe</dt><dd><c:out value="${etudiant.sexe}"/></dd>
      <dt>Niveau</dt><dd><c:out value="${etudiant.niveau}"/></dd>
      <dt>Mention</dt><dd><c:out value="${etudiant.mention}"/></dd>
      <dt>Parcours</dt><dd><c:out value="${etudiant.parcours}"/></dd>
      <dt>Année universitaire</dt><dd><c:out value="${etudiant.anneeUniv}"/></dd>
      <dt>Adresse</dt><dd><c:out value="${etudiant.adresse}"/></dd>
      <dt>CIN</dt><dd><c:out value="${etudiant.cin}"/></dd>
      <dt>E-mail</dt><dd><c:out value="${etudiant.email}"/></dd>
      <dt>Téléphone</dt><dd><c:out value="${etudiant.telephone}"/></dd>
      <dt>Numéro du baccalauréat</dt><dd><c:out value="${etudiant.numeroBacc}"/></dd>
      <dt>Année du baccalauréat</dt><dd><c:out value="${etudiant.anneeBacc}"/></dd>
      <dt>Statut</dt><dd><c:out value="${etudiant.statutInscription}"/></dd>
      
      <c:if test="${niveau == 'M1'}">
        <dt>Licence</dt><dd><c:out value="${etudiant.licence}"/></dd>
        <dt>Année de la licence</dt><dd><c:out value="${etudiant.anneeLicence}"/></dd>
      </c:if>
    </dl>
    </section>
  </c:if>
  
  <p><a class="bouton" href="${pageContext.request.contextPath}/admin/inscrits?niveau=${niveau}">Retour à la liste</a></p>
</main>
</body>
</html>
