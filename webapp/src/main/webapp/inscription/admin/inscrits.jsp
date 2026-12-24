<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Inscrits ${niveau} — Administration</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin-inscrits.css">
</head>
<body>
<%@ include file="fragments/entete.jsp" %>
  <div class="page-head">
    <div><h1>Inscrits ${niveau}</h1><p>Liste officielle de la scolarité.</p></div>
    <div class="row-actions">
      <span class="page-meta"><c:out value="${totalL1 != null ? totalL1 : 0}"/> L1 · <c:out value="${totalM1 != null ? totalM1 : 0}"/> M1</span>
      <a class="btn primary" href="${pageContext.request.contextPath}/admin/inscrits?action=ajouter&amp;niveau=${niveau}">+ Ajouter</a>
    </div>
  </div>

  <nav class="tabs">
    <a class="${niveau == 'L1' ? 'active' : ''}" href="${pageContext.request.contextPath}/admin/inscrits?niveau=L1">Licence 1</a>
    <a class="${niveau == 'M1' ? 'active' : ''}" href="${pageContext.request.contextPath}/admin/inscrits?niveau=M1">Master 1</a>
  </nav>

  <form class="filters" method="get" action="${pageContext.request.contextPath}/admin/inscrits">
    <input type="hidden" name="niveau" value="${niveau}">
    <div class="field"><label for="recherche">Recherche</label><input id="recherche" name="recherche" value="<c:out value='${recherche}'/>" placeholder="Nom, n° inscription, n° bac…"></div>
    <div class="field"><label for="mention">Mention</label>
      <select id="mention" name="mention"><option value="">Toutes</option>
        <c:forEach var="m" items="${mentions}"><option value="<c:out value='${m}'/>" ${m == mentionChoisie ? 'selected' : ''}><c:out value="${m}"/></option></c:forEach>
      </select>
    </div>
    <div class="field"><label for="parcours">Parcours</label><input id="parcours" name="parcours" value="<c:out value='${parcoursChoisi}'/>" placeholder="Ex : Génie logiciel"></div>
    <div class="field"><label for="tri">Tri</label>
      <select id="tri" name="tri">
        <option value="">Par défaut</option>
        <option value="nom" ${tri == 'nom' ? 'selected' : ''}>Nom</option>
        <option value="numero" ${tri == 'numero' ? 'selected' : ''}>Numéro</option>
        <option value="annee" ${tri == 'annee' ? 'selected' : ''}>Année</option>
      </select>
    </div>
    <button class="btn" type="submit">Filtrer</button>
  </form>

  <details class="panel tools">
    <summary>Exporter et données de démonstration</summary>
    <div class="actions" style="margin-top:12px;">
      <a class="btn" href="${pageContext.request.contextPath}/admin/inscrits?action=exporter&amp;niveau=${niveau}&amp;mention=<c:out value='${mentionChoisie}'/>&amp;parcours=<c:out value='${parcoursChoisi}'/>&amp;recherche=<c:out value='${recherche}'/>">Exporter CSV</a>
      <form method="post" action="${pageContext.request.contextPath}/admin/inscrits">
        <input type="hidden" name="csrf" value="<c:out value='${csrf}'/>"><input type="hidden" name="niveau" value="${niveau}">
        <input type="hidden" name="action" value="charger_exemples"><button class="btn" type="submit">Charger les exemples</button>
      </form>
      <a class="btn danger" href="${pageContext.request.contextPath}/admin/inscrits?action=reinitialiser&amp;niveau=${niveau}">Réinitialiser les données fictives</a>
    </div>
  </details>

  <div class="panel table-wrap">
    <table>
      <thead><tr><th>Numéro</th><th>Étudiant</th><th>Mention / parcours</th><th>Année</th><th>Statut</th><th></th></tr></thead>
      <tbody>
        <c:forEach var="e" items="${etudiants}">
          <tr>
            <td><strong><c:out value="${e.numeroInscription}"/></strong></td>
            <td><c:out value="${e.nom}"/> <c:out value="${e.prenom}"/></td>
            <td><c:out value="${e.mention}"/><span class="sub"><c:out value="${e.parcours}"/></span></td>
            <td><c:out value="${e.anneeUniv}"/></td>
            <td><span class="badge ${e.statutInscription == 'Inscrit' ? 'ok' : (e.statutInscription == 'En attente' ? 'warn' : 'neu')}"><c:out value="${e.statutInscription}"/></span></td>
            <td><div class="row-actions">
              <a class="btn link" href="${pageContext.request.contextPath}/admin/inscrits?action=detail&amp;niveau=${niveau}&amp;id=${e.id}">Voir</a>
              <a class="btn link" href="${pageContext.request.contextPath}/admin/inscrits?action=modifier&amp;niveau=${niveau}&amp;id=${e.id}">Modifier</a>
              <a class="btn link danger" href="${pageContext.request.contextPath}/admin/inscrits?action=confirmer_suppression&amp;niveau=${niveau}&amp;id=${e.id}">Supprimer</a>
            </div></td>
          </tr>
        </c:forEach>
        <c:if test="${empty etudiants}"><tr><td colspan="6">Aucun étudiant trouvé pour ces critères.</td></tr></c:if>
      </tbody>
    </table>
  </div>
</main>
</body>
</html>
