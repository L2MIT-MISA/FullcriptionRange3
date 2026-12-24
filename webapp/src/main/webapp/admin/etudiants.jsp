<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Étudiants — Administration</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin-inscrits.css">
</head>
<body>
<%@ include file="fragments/entete.jsp" %>
  <div class="page-head"><div><h1>Étudiants</h1><p>Dossiers d'inscription et de réinscription.</p></div>
    <span class="page-meta"><c:out value="${etudiants != null ? etudiants.size() : 0}"/> résultat(s)</span>
  </div>

  <nav class="tabs">
    <a class="${source != 'reinscription' ? 'active' : ''}" href="${pageContext.request.contextPath}/admin/etudiants?source=inscription">Inscription</a>
    <c:if test="${connecte.superAdmin}">
      <a class="${source == 'reinscription' ? 'active' : ''}" href="${pageContext.request.contextPath}/admin/etudiants?source=reinscription">Réinscription</a>
    </c:if>
  </nav>

  <form class="filters" method="get" action="${pageContext.request.contextPath}/admin/etudiants">
    <input type="hidden" name="source" value="${source}">
    <div class="field"><label for="recherche">Recherche</label><input id="recherche" name="recherche" value="<c:out value='${recherche}'/>" placeholder="Nom, matricule, n° bac…"></div>
    <c:if test="${source != 'reinscription'}">
      <div class="field"><label for="niveau">Niveau</label><select id="niveau" name="niveau"><option value="">Tous</option><option value="L1" ${niveau == 'L1' ? 'selected' : ''}>L1</option><option value="M1" ${niveau == 'M1' ? 'selected' : ''}>M1</option></select></div>
      <div class="field"><label for="mention">Mention</label>
        <select id="mention" name="mention"><option value="">Toutes</option>
          <c:forEach var="m" items="${mentions}"><option value="<c:out value='${m}'/>" ${m == mentionChoisie ? 'selected' : ''}><c:out value="${m}"/></option></c:forEach>
        </select>
      </div>
    </c:if>
    <button class="btn" type="submit">Filtrer</button>
  </form>

  <div class="panel table-wrap">
    <table>
      <thead>
        <c:choose>
          <c:when test="${source == 'reinscription'}"><tr><th>Matricule</th><th>Étudiant</th><th>Année</th><th>Décision</th><th>Niveau</th><th></th></tr></c:when>
          <c:otherwise><tr><th>Numéro</th><th>Étudiant</th><th>Mention / parcours</th><th>Année</th><th>Statut</th><th></th></tr></c:otherwise>
        </c:choose>
      </thead>
      <tbody>
        <c:if test="${source == 'reinscription'}">
          <c:forEach var="e" items="${etudiants}">
            <tr><td><strong><c:out value="${e.matricule}"/></strong></td><td><c:out value="${e.nom}"/> <c:out value="${e.prenom}"/></td>
              <td><c:out value="${e.annee}"/></td><td><span class="badge ${e.decision == 'ADMIS' ? 'ok' : (e.decision == 'REDOUBLANT' ? 'warn' : 'err')}"><c:out value="${e.decision}"/></span></td>
              <td><c:out value="${e.niveau}"/></td>
              <td><form method="post" action="${pageContext.request.contextPath}/admin/etudiants">
                <input type="hidden" name="csrf" value="<c:out value='${csrf}'/>"><input type="hidden" name="source" value="reinscription">
                <input type="hidden" name="action" value="supprimer"><input type="hidden" name="id" value="${e.id}">
                <button class="btn link danger" type="submit">Supprimer</button></form></td>
            </tr>
          </c:forEach>
        </c:if>
        <c:if test="${source != 'reinscription'}">
          <c:forEach var="e" items="${etudiants}">
            <tr><td><strong><c:out value="${e.numeroInscription}"/></strong></td><td><c:out value="${e.nom}"/> <c:out value="${e.prenom}"/></td>
              <td><c:out value="${e.mention}"/><span class="sub"><c:out value="${e.parcours}"/></span></td>
              <td><c:out value="${e.anneeUniv}"/></td><td><span class="badge ${e.statutInscription == 'Inscrit' ? 'ok' : 'neu'}"><c:out value="${e.statutInscription}"/></span></td>
              <td><div class="row-actions">
                <a class="btn link" href="${pageContext.request.contextPath}/admin/inscrits?action=detail&amp;niveau=${e.niveau}&amp;id=${e.id}">Fiche</a>
                <a class="btn link" href="${pageContext.request.contextPath}/admin/inscrits?action=modifier&amp;niveau=${e.niveau}&amp;id=${e.id}">Modifier</a>
                <form method="post" action="${pageContext.request.contextPath}/admin/etudiants">
                  <input type="hidden" name="csrf" value="<c:out value='${csrf}'/>"><input type="hidden" name="source" value="inscription">
                  <input type="hidden" name="niveau" value="${e.niveau}"><input type="hidden" name="action" value="supprimer"><input type="hidden" name="id" value="${e.id}">
                  <button class="btn link danger" type="submit">Supprimer</button></form>
              </div></td>
            </tr>
          </c:forEach>
        </c:if>
        <c:if test="${empty etudiants}"><tr><td colspan="6">Aucun étudiant trouvé.</td></tr></c:if>
      </tbody>
    </table>
  </div>
</main>
</body>
</html>
