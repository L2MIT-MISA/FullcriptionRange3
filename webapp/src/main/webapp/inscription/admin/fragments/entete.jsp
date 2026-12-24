  <header class="topbar">
    <div class="container">
      <a class="brand" href="${pageContext.request.contextPath}/admin"><span class="blason">F</span><span>Scolarité<small>Administration</small></span></a>
      <nav class="nav" aria-label="Navigation administrateur">
        <a class="active" href="${pageContext.request.contextPath}/admin/inscrits">Inscrits</a>
        <a href="${pageContext.request.contextPath}/admin/liste-admis">Autorisés</a>
        <a href="${pageContext.request.contextPath}/admin/etudiants">Étudiants</a>
        <c:if test="${sessionScope.admin.superAdmin}">
          <a href="${pageContext.request.contextPath}/admin/admins">Comptes</a>
          <a href="${pageContext.request.contextPath}/admin/parametres">Paramètres</a>
        </c:if>
        <form method="post" action="${pageContext.request.contextPath}/admin/logout">
          <input type="hidden" name="csrf" value="<c:out value='${csrf}'/>">
          <button class="logout" type="submit">Déconnexion</button>
        </form>
      </nav>
    </div>
  </header>
<main class="container">
  <c:if test="${not empty flashOk}"><p class="notice ok"><c:out value="${flashOk}"/></p></c:if>
  <c:if test="${not empty flashErr}"><p class="notice err"><c:out value="${flashErr}"/></p></c:if>
  <c:if test="${not empty erreur}"><p class="notice err"><c:out value="${erreur}"/></p></c:if>
