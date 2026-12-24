<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Paramètres — Administration</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin-inscrits.css">
</head>
<body>
<%@ include file="fragments/entete.jsp" %>
  <div class="page-head"><div><h1>Paramètres</h1><p>Campagne de préinscription.</p></div></div>

  <div class="panel" style="max-width:560px;">
    <c:choose>
      <c:when test="${not empty annee}">
        <h2>Année <c:out value="${annee.libelle}"/></h2>
        <dl class="details">
          <dt>Ouverture</dt><dd><c:out value="${annee.dateOuverture}"/></dd>
          <dt>Fermeture</dt><dd><c:out value="${annee.dateFermeture}"/></dd>
          <dt>Date limite de préinscription</dt><dd><c:out value="${annee.dateLimitePreinscription == null ? 'Aucune' : annee.dateLimitePreinscription}"/></dd>
        </dl>
        <form method="post" action="${pageContext.request.contextPath}/admin/parametres" style="margin-top:20px;">
          <input type="hidden" name="csrf" value="<c:out value='${csrf}'/>"><input type="hidden" name="action" value="date_limite">
          <div class="field"><label for="dateLimite">Nouvelle date limite</label>
            <input id="dateLimite" name="dateLimite" type="datetime-local"
                   value="<c:out value='${annee.dateLimitePreinscription}'/>" required></div>
          <div class="actions"><button class="btn primary" type="submit">Enregistrer</button></div>
        </form>
      </c:when>
      <c:otherwise><p class="notice err">Aucune année universitaire active.</p></c:otherwise>
    </c:choose>
  </div>
</main>
</body>
</html>
