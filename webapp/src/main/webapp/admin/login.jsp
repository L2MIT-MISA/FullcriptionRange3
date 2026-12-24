<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Connexion — Administration</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin-inscrits.css">
</head>
<body>
  <header class="topbar">
    <div class="container">
      <a class="brand" href="${pageContext.request.contextPath}/Admission.jsp"><span class="blason">F</span><span>Scolarité<small>Administration</small></span></a>
    </div>
  </header>
<main class="container">
  <div class="auth-wrap">
    <div class="page-head"><div><h1>Connexion</h1><p>Accédez à l'espace administrateur.</p></div></div>
    <div class="panel">
      <c:if test="${not empty erreur}"><p class="notice err" role="alert"><c:out value="${erreur}"/></p></c:if>
      <form method="post" action="${pageContext.request.contextPath}/admin/login">
        <input type="hidden" name="csrf" value="<c:out value='${csrf}'/>">
        <div class="field" style="margin-bottom:14px;">
          <label for="identifiant">Identifiant</label>
          <input type="text" id="identifiant" name="identifiant" value="<c:out value='${param.identifiant}'/>" autocomplete="username" required autofocus>
        </div>
        <div class="field">
          <label for="motDePasse">Mot de passe</label>
          <input type="password" id="motDePasse" name="motDePasse" autocomplete="current-password" required>
        </div>
        <div class="actions"><button class="btn primary" type="submit">Se connecter</button>
          <a class="btn link" href="${pageContext.request.contextPath}/Admission.jsp">Retour à l'accueil</a></div>
      </form>
    </div>
  </div>
</main>
</body>
</html>
