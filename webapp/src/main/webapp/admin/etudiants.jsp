<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titrePage" value="Étudiants"/>
<c:set var="descriptionPage" value="Consultez les étudiants inscrits et supprimez un étudiant si nécessaire."/>
<%@ include file="fragments/entete.jsp" %>

    <c:if test="${param.ok == '1'}">
        <p class="succes" role="status">Opération enregistrée.</p>
    </c:if>
    <c:if test="${not empty erreur}">
        <p class="erreur" role="alert"><c:out value="${erreur}"/></p>
    </c:if>

    <nav class="tabs-admin" aria-label="Sources des étudiants">
        <a href="${pageContext.request.contextPath}/admin/etudiants?source=inscription&amp;niveau=L1"
           class="${source == 'inscription' and niveau == 'L1' ? 'actif' : ''}">Inscription L1</a>
        <a href="${pageContext.request.contextPath}/admin/etudiants?source=inscription&amp;niveau=M1"
           class="${source == 'inscription' and niveau == 'M1' ? 'actif' : ''}">Inscription M1</a>
        <c:if test="${sessionScope.admin.superAdmin}">
            <a href="${pageContext.request.contextPath}/admin/etudiants?source=reinscription"
               class="${source == 'reinscription' ? 'actif' : ''}">Réinscription</a>
        </c:if>
    </nav>

    <section class="carte carte-large">
        <h2>Filtrer</h2>
        <form class="filtres" method="get" action="${pageContext.request.contextPath}/admin/etudiants">
            <input type="hidden" name="source" value="${source}">
            <c:if test="${source == 'inscription'}">
                <input type="hidden" name="niveau" value="${niveau}">
                <c:if test="${sessionScope.admin.superAdmin}">
                    <div class="champ">
                        <label for="mention">Mention</label>
                        <input id="mention" name="mention" value="<c:out value='${mentionChoisie}'/>">
                    </div>
                </c:if>
            </c:if>
            <div class="champ">
                <label for="recherche">Recherche</label>
                <input id="recherche" name="recherche" value="<c:out value='${recherche}'/>"
                       placeholder="Matricule, numéro de bac, nom, prénom">
            </div>
            <button class="bouton bouton-secondaire" type="submit">Filtrer</button>
        </form>
        <c:if test="${source == 'inscription' and not sessionScope.admin.superAdmin}">
            <p class="note">Mention : <c:out value="${sessionScope.admin.mention}"/></p>
        </c:if>
    </section>

    <section class="carte carte-large">
        <h2>
            <c:choose>
                <c:when test="${source == 'reinscription'}">Étudiants de la réinscription</c:when>
                <c:otherwise>Inscrits — <c:out value="${niveau}"/></c:otherwise>
            </c:choose>
        </h2>
        <div class="tableau-wrap">
            <table class="tableau">
                <c:choose>
                    <c:when test="${source == 'reinscription'}">
                        <thead>
                        <tr>
                            <th scope="col">Matricule</th>
                            <th scope="col">Étudiant</th>
                            <th scope="col">Niveau</th>
                            <th scope="col">Décision</th>
                            <th scope="col">Année</th>
                            <th scope="col">Actions</th>
                        </tr>
                        </thead>
                        <tbody>
                        <c:forEach var="e" items="${etudiants}">
                            <tr>
                                <td><c:out value="${e.matricule}"/></td>
                                <td><c:out value="${e.nom}"/> <c:out value="${e.prenom}"/></td>
                                <td><c:out value="${e.niveau}"/></td>
                                <td><c:out value="${e.decision}"/></td>
                                <td><c:out value="${e.annee}"/></td>
                                <td>
                                    <div class="actions">
                                        <a class="bouton bouton-secondaire"
                                           href="${pageContext.request.contextPath}/admin/etudiants?source=reinscription&amp;action=detail&amp;id=${e.id}">Voir</a>
                                        <form method="post" action="${pageContext.request.contextPath}/admin/etudiants">
                                            <input type="hidden" name="csrf" value="${csrf}">
                                            <input type="hidden" name="action" value="supprimer">
                                            <input type="hidden" name="source" value="reinscription">
                                            <input type="hidden" name="id" value="${e.id}">
                                            <button class="bouton-lien danger" type="submit">Supprimer</button>
                                        </form>
                                    </div>
                                </td>
                            </tr>
                        </c:forEach>
                        <c:if test="${empty etudiants}">
                            <tr><td colspan="6">Aucun étudiant trouvé.</td></tr>
                        </c:if>
                        </tbody>
                    </c:when>
                    <c:otherwise>
                        <thead>
                        <tr>
                            <th scope="col">Numéro</th>
                            <th scope="col">Étudiant</th>
                            <th scope="col">Naissance</th>
                            <th scope="col">Mention / parcours</th>
                            <th scope="col">Année</th>
                            <th scope="col">Statut</th>
                            <th scope="col">Actions</th>
                        </tr>
                        </thead>
                        <tbody>
                        <c:forEach var="e" items="${etudiants}">
                            <tr>
                                <td><c:out value="${e.numeroInscription}"/></td>
                                <td><c:out value="${e.nom}"/> <c:out value="${e.prenom}"/></td>
                                <td><c:out value="${e.dateNaissance}"/></td>
                                <td>
                                    <c:out value="${e.mention}"/>
                                    <br><span class="note"><c:out value="${e.parcours}"/></span>
                                </td>
                                <td><c:out value="${e.anneeUniv}"/></td>
                                <td><c:out value="${e.statutInscription}"/></td>
                                <td>
                                    <div class="actions">
                                        <a class="bouton bouton-secondaire"
                                           href="${pageContext.request.contextPath}/admin/etudiants?source=inscription&amp;niveau=${niveau}&amp;action=detail&amp;id=${e.id}">Voir</a>
                                        <form method="post" action="${pageContext.request.contextPath}/admin/etudiants">
                                            <input type="hidden" name="csrf" value="${csrf}">
                                            <input type="hidden" name="action" value="supprimer">
                                            <input type="hidden" name="source" value="inscription">
                                            <input type="hidden" name="niveau" value="${niveau}">
                                            <input type="hidden" name="id" value="${e.id}">
                                            <button class="bouton-lien danger" type="submit">Supprimer</button>
                                        </form>
                                    </div>
                                </td>
                            </tr>
                        </c:forEach>
                        <c:if test="${empty etudiants}">
                            <tr><td colspan="7">Aucun étudiant trouvé.</td></tr>
                        </c:if>
                        </tbody>
                    </c:otherwise>
                </c:choose>
            </table>
        </div>
    </section>
<%@ include file="fragments/pied.jsp" %>
