<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Réinitialiser les données fictives</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin-inscrits.css">
</head>
<body>
<%@ include file="fragments/entete.jsp" %>
  <div class="page-head"><div><h1>Réinitialiser les données fictives</h1><p>Seules les lignes d'exemple seront supprimées.</p></div>
    <a class="btn" href="${pageContext.request.contextPath}/admin/inscrits?niveau=${niveau}">Retour</a>
  </div>
  <div class="panel" style="max-width:560px;">
    <p class="notice err"><c:out value="${totalFictives}"/> étudiant(s) d'exemple seront supprimés (<c:out value="${fictivesL1}"/> L1, <c:out value="${fictivesM1}"/> M1). Les autres inscriptions restent intactes.</p>
    <div class="actions">
      <form method="post" action="${pageContext.request.contextPath}/admin/inscrits">
        <input type="hidden" name="csrf" value="<c:out value='${csrf}'/>"><input type="hidden" name="niveau" value="${niveau}">
        <input type="hidden" name="action" value="reinitialiser_confirmer">
        <button class="btn danger" type="submit">Confirmer la suppression</button>
      </form>
      <a class="btn" href="${pageContext.request.contextPath}/admin/inscrits?niveau=${niveau}">Annuler</a>
    </div>
  </div>
<%@ include file="fragments/pied.jsp" %>
</body>
</html>
