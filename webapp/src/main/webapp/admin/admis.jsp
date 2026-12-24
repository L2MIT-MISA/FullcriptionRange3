<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Autorisés — Administration</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin-inscrits.css">
</head>
<body>
<%@ include file="fragments/entete.jsp" %>
  <div class="page-head">
    <div><h1>Étudiants autorisés</h1><p>Accès au parcours d'inscription.</p></div>
    <span class="page-meta"><c:out value="${autorises != null ? autorises.size() : 0}"/> résultat(s)</span>
  </div>

  <form class="filters" method="get" action="${pageContext.request.contextPath}/admin/liste-admis">
    <div class="field"><label for="recherche">Recherche</label><input id="recherche" name="recherche" value="<c:out value='${recherche}'/>" placeholder="Nom, n° bac…"></div>
    <div class="field"><label for="niveau">Niveau</label>
      <select id="niveau" name="niveau"><option value="">Tous</option><option value="L1" ${niveau == 'L1' ? 'selected' : ''}>L1</option><option value="M1" ${niveau == 'M1' ? 'selected' : ''}>M1</option></select>
    </div>
    <div class="field"><label for="mention">Mention</label>
      <select id="mention" name="mention"><option value="">Toutes</option>
        <c:forEach var="m" items="${mentions}"><option value="<c:out value='${m}'/>" ${m == mentionChoisie ? 'selected' : ''}><c:out value="${m}"/></option></c:forEach>
      </select>
    </div>
    <button class="btn" type="submit">Filtrer</button>
  </form>

  <details class="panel tools">
    <summary>Ajouter un étudiant autorisé</summary>
    <form method="post" action="${pageContext.request.contextPath}/admin/liste-admis">
      <input type="hidden" name="csrf" value="<c:out value='${csrf}'/>"><input type="hidden" name="action" value="ajouter">
      <div class="form-grid">
        <div class="field"><label for="numeroBacc">N° de baccalauréat <span class="required">*</span></label><input id="numeroBacc" name="numeroBacc" required></div>
        <div class="field"><label for="nivAjout">Niveau <span class="required">*</span></label><select id="nivAjout" name="niveau" required><option value="L1">L1</option><option value="M1">M1</option></select></div>
        <div class="field"><label for="nom">Nom</label><input id="nom" name="nom"></div>
        <div class="field"><label for="prenom">Prénom</label><input id="prenom" name="prenom"></div>
        <c:if test="${connecte.superAdmin}"><div class="field"><label for="mentionAjout">Mention <span class="required">*</span></label><input id="mentionAjout" name="mention" required></div></c:if>
        <div class="field"><label for="parcours">Parcours <span class="required">*</span></label><input id="parcours" name="parcours" required></div>
      </div>
      <div class="actions"><label style="font-weight:normal; color:var(--texte);"><input type="checkbox" name="admis" checked style="width:auto;"> Autorisé</label>
        <button class="btn primary" type="submit">Ajouter</button></div>
    </form>
  </details>

  <div class="panel table-wrap">
    <table>
      <thead><tr><th>N° bac</th><th>Étudiant</th><th>Niveau</th><th>Mention / parcours</th><th>Accès</th><th></th></tr></thead>
      <tbody>
        <c:forEach var="a" items="${autorises}">
          <tr>
            <td><strong><c:out value="${a.numeroBacc}"/></strong></td>
            <td><c:out value="${a.nom}"/> <c:out value="${a.prenom}"/></td>
            <td><c:out value="${a.niveau}"/></td>
            <td><c:out value="${a.mention}"/><span class="sub"><c:out value="${a.parcours}"/></span></td>
            <td><span class="badge ${a.admis ? 'ok' : 'err'}">${a.admis ? 'Autorisé' : 'Refusé'}</span></td>
            <td><div class="row-actions">
              <form method="post" action="${pageContext.request.contextPath}/admin/liste-admis">
                <input type="hidden" name="csrf" value="<c:out value='${csrf}'/>"><input type="hidden" name="action" value="basculer">
                <input type="hidden" name="numeroBacc" value="<c:out value='${a.numeroBacc}'/>"><input type="hidden" name="niveau" value="${a.niveau}">
                <input type="hidden" name="mention" value="<c:out value='${a.mention}'/>"><input type="hidden" name="parcours" value="<c:out value='${a.parcours}'/>">
                <button class="btn link" type="submit">Basculer</button>
              </form>
              <form method="post" action="${pageContext.request.contextPath}/admin/liste-admis">
                <input type="hidden" name="csrf" value="<c:out value='${csrf}'/>"><input type="hidden" name="action" value="supprimer">
                <input type="hidden" name="numeroBacc" value="<c:out value='${a.numeroBacc}'/>"><input type="hidden" name="niveau" value="${a.niveau}">
                <input type="hidden" name="mention" value="<c:out value='${a.mention}'/>"><input type="hidden" name="parcours" value="<c:out value='${a.parcours}'/>">
                <button class="btn link danger" type="submit">Supprimer</button>
              </form>
            </div></td>
          </tr>
        </c:forEach>
        <c:if test="${empty autorises}"><tr><td colspan="6">Aucun étudiant autorisé.</td></tr></c:if>
      </tbody>
    </table>
  </div>
</main>
</body>
</html>
