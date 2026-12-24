<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Comptes — Administration</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin-inscrits.css">
</head>
<body>
<%@ include file="fragments/entete.jsp" %>
  <div class="page-head">
    <div><h1>Comptes administrateurs</h1><p>Création et activation des accès.</p></div>
    <span class="page-meta"><c:out value="${administrateurs != null ? administrateurs.size() : 0}"/> compte(s)</span>
  </div>

  <details class="panel tools">
    <summary>Nouvel administrateur</summary>
    <form method="post" action="${pageContext.request.contextPath}/admin/admins">
      <input type="hidden" name="csrf" value="<c:out value='${csrf}'/>"><input type="hidden" name="action" value="creer">
      <div class="form-grid">
        <div class="field"><label for="identifiant">Identifiant <span class="required">*</span></label><input id="identifiant" name="identifiant" required></div>
        <div class="field"><label for="nom">Nom <span class="required">*</span></label><input id="nom" name="nom" required></div>
        <div class="field"><label for="mention">Mention <span class="required">*</span></label><input id="mention" name="mention" required></div>
        <div class="field"><label for="motDePasse">Mot de passe <span class="required">*</span></label><input id="motDePasse" name="motDePasse" type="password" required></div>
      </div>
      <div class="actions"><label style="font-weight:normal; color:var(--texte);"><input type="checkbox" name="superAdmin" style="width:auto;"> Super administrateur</label>
        <button class="btn primary" type="submit">Créer</button></div>
    </form>
  </details>

  <div class="panel table-wrap">
    <table>
      <thead><tr><th>Identifiant</th><th>Nom</th><th>Mention</th><th>Rôle</th><th>Statut</th><th></th></tr></thead>
      <tbody>
        <c:forEach var="cpt" items="${administrateurs}">
          <tr>
            <td><strong><c:out value="${cpt.identifiant}"/></strong></td>
            <td><c:out value="${cpt.nom}"/></td>
            <td><c:out value="${cpt.mention}"/></td>
            <td><span class="badge ${cpt.superAdmin ? 'blue' : 'neu'}">${cpt.superAdmin ? 'Super admin' : 'Admin'}</span></td>
            <td><span class="badge ${cpt.actif ? 'ok' : 'err'}">${cpt.actif ? 'Actif' : 'Désactivé'}</span></td>
            <td>
              <form method="post" action="${pageContext.request.contextPath}/admin/admins">
                <input type="hidden" name="csrf" value="<c:out value='${csrf}'/>"><input type="hidden" name="id" value="${cpt.id}">
                <input type="hidden" name="action" value="${cpt.actif ? 'inactif' : 'actif'}">
                <button class="btn link ${cpt.actif ? 'danger' : ''}" type="submit">${cpt.actif ? 'Désactiver' : 'Activer'}</button>
              </form>
            </td>
          </tr>
        </c:forEach>
      </tbody>
    </table>
  </div>
</main>
</body>
</html>
