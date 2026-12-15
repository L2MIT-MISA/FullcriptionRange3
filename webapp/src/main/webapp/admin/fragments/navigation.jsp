<nav class="navigation-admin" aria-label="Navigation administrateur">
    <a class="lien-secondaire" href="${pageContext.request.contextPath}/admin/liste-admis">Étudiants autorisés</a>
    <a class="lien-secondaire" href="${pageContext.request.contextPath}/admin/etudiants">Étudiants</a>
    <c:if test="${sessionScope.admin.superAdmin}">
        <a class="lien-secondaire" href="${pageContext.request.contextPath}/admin/admins">Comptes</a>
        <a class="lien-secondaire" href="${pageContext.request.contextPath}/admin/parametres">Paramètres</a>
    </c:if>
</nav>
