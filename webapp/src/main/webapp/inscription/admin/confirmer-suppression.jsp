<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Confirmer la suppression</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin-inscrits.css">
</head>
<body>
<%@ include file="fragments/entete.jsp" %>
  <div class="page-head"><div><h1>Supprimer cet étudiant ?</h1><p>Cette action est définitive.</p></div>
    <a class="btn" href="${pageContext.request.contextPath}/admin/inscrits?niveau=${niveau}">Retour</a>
  </div>
  <div class="panel" style="max-width:560px;">
    <p class="notice err"><strong><c:out value="${etudiant.numeroInscription}"/></strong> — <c:out value="${etudiant.nom}"/> <c:out value="${etudiant.prenom}"/> (<c:out value="${etudiant.mention}"/> · <c:out value="${etudiant.parcours}"/>)</p>
    <div class="actions">
      <form method="post" action="${pageContext.request.contextPath}/admin/inscrits">
        <input type="hidden" name="csrf" value="<c:out value='${csrf}'/>"><input type="hidden" name="niveau" value="${niveau}">
        <input type="hidden" name="action" value="supprimer"><input type="hidden" name="id" value="${etudiant.id}">
        <button class="btn danger" type="submit">Supprimer</button>
      </form>
      <a class="btn" href="${pageContext.request.contextPath}/admin/inscrits?niveau=${niveau}">Annuler</a>
    </div>
  </div>
<%@ include file="fragments/pied.jsp" %>
</body>
</html>
