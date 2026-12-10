<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Liste officielle des inscrits — ${niveau}</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/admission.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin-inscrits.css">
</head>
<body>
<main class="container">
  
  <nav class="admin-nav">
    <div class="admin-nav-brand">Scolarité — Administration</div>
    <div class="admin-nav-links">
      <a class="nav-pill ${niveau == 'L1' ? 'active' : ''}" href="${pageContext.request.contextPath}/admin/inscrits?niveau=L1">Licence 1 (L1)</a>
      <a class="nav-pill ${niveau == 'M1' ? 'active' : ''}" href="${pageContext.request.contextPath}/admin/inscrits?niveau=M1">Master 1 (M1)</a>
      <a class="nav-pill primary" href="${pageContext.request.contextPath}/admin/inscrits?action=ajouter&amp;niveau=${niveau}">+ Ajouter un inscrit</a>
      <form method="post" action="${pageContext.request.contextPath}/admin/logout" style="margin:0;">
        <input type="hidden" name="csrf" value="<c:out value='${csrf}'/>">
        <button type="submit" class="nav-pill" style="background:#f1f5f9; border:none; cursor:pointer;">Déconnexion</button>
      </form>
    </div>
  </nav>

  <header>
    <h1>Liste officielle des inscrits — <c:out value="${niveau}"/></h1>
    <p>Consultez, filtrez et gérez les étudiants inscrits par mention et parcours.</p>
  </header>

  
  <c:if test="${not empty flashOk}"><p role="status"><c:out value="${flashOk}"/></p></c:if>
  <c:if test="${not empty flashErr}"><p role="alert"><c:out value="${flashErr}"/></p></c:if>

  
  <form method="get" action="${pageContext.request.contextPath}/admin/inscrits" class="filtres">
    <input type="hidden" name="niveau" value="${niveau}">
    <div class="filter-group">
      <label for="mention">Mention</label>
      <select id="mention" name="mention">
        <option value="">Toutes les mentions</option>
        <c:forEach var="m" items="${mentions}">
          <option value="<c:out value='${m}'/>" ${m == mentionChoisie ? 'selected' : ''}>
            <c:out value="${m}"/>
          </option>
        </c:forEach>
      </select>
    </div>
    <div class="filter-group">
      <label for="parcours">Parcours</label>
      <input id="parcours" name="parcours" value="<c:out value='${parcoursChoisi}'/>" placeholder="Ex: Génie Logiciel">
    </div>
    <button type="submit">Filtrer</button>
  </form>

  
  <table>
    <thead>
      <tr>
        <th>Numéro</th>
        <th>Nom & Prénom</th>
        <th>Mention / Parcours</th>
        <th>Année</th>
        <th>Statut</th>
        <th style="text-align:center;">Actions</th>
      </tr>
    </thead>
    <tbody>
      <c:forEach var="e" items="${etudiants}">
        <tr>
          <td><strong><c:out value="${e.numeroInscription}"/></strong></td>
          <td><c:out value="${e.nom}"/> <c:out value="${e.prenom}"/></td>
          <td><c:out value="${e.mention}"/><br><small style="color:#607089;"><c:out value="${e.parcours}"/></small></td>
          <td><c:out value="${e.anneeUniv}"/></td>
          <td>
            <span class="badge ${e.statutInscription == 'Inscrit' ? 'inscrit' : (e.statutInscription == 'En attente' ? 'attente' : 'autre')}">
              <c:out value="${e.statutInscription}"/>
            </span>
          </td>
          <td style="text-align:center; white-space:nowrap;">
            <a class="bouton" style="padding:6px 12px; font-size:12px; margin-right:6px;" href="${pageContext.request.contextPath}/admin/inscrits?action=detail&amp;niveau=${niveau}&amp;id=${e.id}">Voir</a>
            <form method="post" action="${pageContext.request.contextPath}/admin/inscrits" style="display:inline;">
              <input type="hidden" name="csrf" value="<c:out value='${csrf}'/>">
              <input type="hidden" name="niveau" value="${niveau}">
              <input type="hidden" name="action" value="supprimer">
              <input type="hidden" name="id" value="${e.id}">
              <button type="submit" class="danger">Supprimer</button>
            </form>
          </td>
        </tr>
      </c:forEach>
      <c:if test="${empty etudiants}">
        <tr><td colspan="6" style="text-align:center; padding:32px; color:#607089;">Aucun étudiant trouvé dans la liste officielle.</td></tr>
      </c:if>
    </tbody>
  </table>
</main>
</body>
</html>
