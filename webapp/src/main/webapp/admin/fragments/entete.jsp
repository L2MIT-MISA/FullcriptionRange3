  <header class="topbar">
    <div class="container">
      <a class="brand" href="${pageContext.request.contextPath}/admin"><span class="blason">F</span><span>Scolarité<small>Administration</small></span></a>
      <nav class="nav" aria-label="Navigation administrateur">
        <a class="${section == 'tableau' ? 'active' : ''}" href="${pageContext.request.contextPath}/admin">Tableau de bord</a>
        <a class="${section == 'inscrits' ? 'active' : ''}" href="${pageContext.request.contextPath}/admin/inscrits">Inscrits</a>
        <a class="${section == 'admis' ? 'active' : ''}" href="${pageContext.request.contextPath}/admin/liste-admis">Autorisés</a>
        <a class="${section == 'etudiants' ? 'active' : ''}" href="${pageContext.request.contextPath}/admin/etudiants">Étudiants</a>
        <c:if test="${connecte.superAdmin}">
          <a class="${section == 'comptes' ? 'active' : ''}" href="${pageContext.request.contextPath}/admin/admins">Comptes</a>
          <a class="${section == 'parametres' ? 'active' : ''}" href="${pageContext.request.contextPath}/admin/parametres">Paramètres</a>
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
