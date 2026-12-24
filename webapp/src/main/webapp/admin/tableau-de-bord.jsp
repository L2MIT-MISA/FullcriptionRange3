<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Tableau de bord — Administration</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin-inscrits.css">
</head>
<body>
<%@ include file="fragments/entete.jsp" %>
  <div class="page-head">
    <div><h1>Bonjour, <c:out value="${connecte.nom}"/></h1><p>Vue d'ensemble de la scolarité.</p></div>
    <span class="page-meta"><c:out value="${connecte.mention}"/> · ${connecte.superAdmin ? 'Super admin' : 'Administrateur'}</span>
  </div>

  <div class="metrics">
    <div class="metric"><b><c:out value="${totalInscritsL1}"/></b><span>Inscrits L1</span></div>
    <div class="metric"><b><c:out value="${totalInscritsM1}"/></b><span>Inscrits M1</span></div>
    <div class="metric"><b><c:out value="${totalAutorises}"/></b><span>Autorisés</span></div>
    <div class="metric"><b><c:out value="${totalComptes}"/></b><span>Comptes</span></div>
  </div>

  <h2 style="font-size:16px; color:var(--admin-accent); margin:0 0 14px;">Accès rapides</h2>
  <div class="links">
    <a class="tile" href="${pageContext.request.contextPath}/admin/inscrits"><b>Inscrits</b><span>Liste officielle, filtres, export</span></a>
    <a class="tile" href="${pageContext.request.contextPath}/admin/liste-admis"><b>Autorisés</b><span>Admettre ou refuser un candidat</span></a>
    <a class="tile" href="${pageContext.request.contextPath}/admin/etudiants"><b>Étudiants</b><span>Dossiers et réinscriptions</span></a>
    <c:if test="${connecte.superAdmin}">
      <a class="tile" href="${pageContext.request.contextPath}/admin/admins"><b>Comptes</b><span>Administrateurs et rôles</span></a>
      <a class="tile" href="${pageContext.request.contextPath}/admin/parametres"><b>Paramètres</b><span>Année active et date limite</span></a>
    </c:if>
  </div>
</main>
</body>
</html>
