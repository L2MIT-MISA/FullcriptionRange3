<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Connexion administration — Scolarité</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/admission.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin-inscrits.css">
</head>
<body>
<main class="container">
  
  <header>
    <h1>Administration des inscrits</h1>
    <p>Connectez-vous pour consulter la liste officielle des étudiants inscrits.</p>
  </header>
  
  <c:if test="${not empty erreur}"><p role="alert"><c:out value="${erreur}"/></p></c:if>
  
  
  <section class="carte">
  <form method="post" action="${pageContext.request.contextPath}/admin/login">
    
    <input type="hidden" name="csrf" value="<c:out value='${csrf}'/>">
    <p><label for="identifiant">Identifiant</label>
       <input id="identifiant" name="identifiant" required autocomplete="username"></p>
    <p><label for="motDePasse">Mot de passe</label>
       <input id="motDePasse" name="motDePasse" type="password" required autocomplete="current-password"></p>
    <p><button type="submit">Se connecter</button></p>
  </form>
  </section>
  <p><a class="bouton" href="${pageContext.request.contextPath}/Admission.jsp">Retour à l'accueil</a></p>
</main>
</body>
</html>
