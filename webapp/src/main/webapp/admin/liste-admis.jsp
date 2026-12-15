<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Étudiants autorisés — Scolarité</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admission.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin.css">
</head>
<body>
<main class="container">
    <header class="entete-admin">
        <div>
            <h1>Étudiants autorisés à l’inscription</h1>
            <p>Gérez la liste des étudiants admis à se connecter à l’espace d’inscription.</p>
        </div>
        <div class="entete-actions">
            <a class="lien-secondaire" href="${pageContext.request.contextPath}/Admission.jsp">Accueil</a>
            <form method="post" action="${pageContext.request.contextPath}/admin/logout">
                <input type="hidden" name="csrf" value="${csrf}">
                <button type="submit" class="bouton bouton-secondaire">Se déconnecter</button>
            </form>
        </div>
    </header>

    <%@ include file="fragments/navigation.jsp" %>

    <c:if test="${param.ok == '1'}">
        <p class="succes" role="status">Opération enregistrée.</p>
    </c:if>
    <c:if test="${not empty erreur}">
        <p class="erreur" role="alert"><c:out value="${erreur}"/></p>
    </c:if>

    <section class="carte carte-large">
        <h2>Filtrer</h2>
        <form class="filtres" method="get" action="${pageContext.request.contextPath}/admin/liste-admis">
            <div class="champ">
                <label for="niveau">Niveau</label>
                <select id="niveau" name="niveau">
                    <option value="">Tous</option>
                    <option value="L1" ${niveauChoisi == 'L1' ? 'selected' : ''}>L1</option>
                    <option value="M1" ${niveauChoisi == 'M1' ? 'selected' : ''}>M1</option>
                </select>
            </div>
            <c:if test="${sessionScope.admin.superAdmin}">
                <div class="champ">
                    <label for="mention">Mention</label>
                    <input id="mention" name="mention" value="<c:out value='${mentionChoisie}'/>">
                </div>
            </c:if>
            <div class="champ">
                <label for="parcours">Parcours</label>
                <input id="parcours" name="parcours" value="<c:out value='${parcoursChoisi}'/>">
            </div>
            <div class="champ">
                <label for="recherche">Recherche</label>
                <input id="recherche" name="recherche" value="<c:out value='${recherche}'/>"
                       placeholder="Numéro de bac, nom, prénom">
            </div>
            <button class="bouton bouton-secondaire" type="submit">Filtrer</button>
        </form>
        <c:if test="${not sessionScope.admin.superAdmin}">
            <p class="note">Mention : <c:out value="${sessionScope.admin.mention}"/></p>
        </c:if>
    </section>

    <section class="carte carte-large">
        <h2>Ajouter un étudiant autorisé</h2>
        <form method="post" action="${pageContext.request.contextPath}/admin/liste-admis">
            <input type="hidden" name="csrf" value="${csrf}">
            <input type="hidden" name="action" value="ajouter">
            <div class="grille-champs">
                <div class="champ">
                    <label for="numeroBacc">Numéro de baccalauréat</label>
                    <input id="numeroBacc" name="numeroBacc" value="<c:out value='${param.numeroBacc}'/>" required>
                </div>
                <div class="champ">
                    <label for="niveauAjout">Niveau</label>
                    <select id="niveauAjout" name="niveau" required>
                        <option value="L1" ${param.niveau == 'L1' ? 'selected' : ''}>L1</option>
                        <option value="M1" ${param.niveau == 'M1' ? 'selected' : ''}>M1</option>
                    </select>
                </div>
                <div class="champ">
                    <label for="nom">Nom</label>
                    <input id="nom" name="nom" value="<c:out value='${param.nom}'/>">
                </div>
                <div class="champ">
                    <label for="prenom">Prénom</label>
                    <input id="prenom" name="prenom" value="<c:out value='${param.prenom}'/>">
                </div>
                <div class="champ">
                    <label for="mentionAjout">Mention</label>
                    <c:choose>
                        <c:when test="${sessionScope.admin.superAdmin}">
                            <input id="mentionAjout" name="mention"
                                   value="<c:out value='${param.mention}'/>" required>
                        </c:when>
                        <c:otherwise>
                            <input id="mentionAjout" value="<c:out value='${sessionScope.admin.mention}'/>"
                                   readonly>
                            <input type="hidden" name="mention"
                                   value="<c:out value='${sessionScope.admin.mention}'/>">
                        </c:otherwise>
                    </c:choose>
                </div>
                <div class="champ">
                    <label for="parcoursAjout">Parcours</label>
                    <input id="parcoursAjout" name="parcours" value="<c:out value='${param.parcours}'/>" required>
                </div>
            </div>
            <label class="case">
                <input type="checkbox" name="admis" value="true"
                       ${empty param.numeroBacc or not empty param.admis ? 'checked' : ''}>
                Étudiant admis
            </label>
            <button type="submit" class="bouton">Ajouter</button>
        </form>
    </section>

    <section class="carte carte-large">
        <h2>Liste des étudiants autorisés</h2>
        <div class="tableau-wrap">
            <table class="tableau">
                <thead>
                <tr>
                    <th scope="col">Numéro bac</th>
                    <th scope="col">Niveau</th>
                    <th scope="col">Nom</th>
                    <th scope="col">Mention</th>
                    <th scope="col">Parcours</th>
                    <th scope="col">Admis</th>
                    <th scope="col">Actions</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="a" items="${etudiants}">
                    <tr>
                        <td><c:out value="${a.numeroBacc}"/></td>
                        <td><c:out value="${a.niveau}"/></td>
                        <td><c:out value="${a.nom}"/> <c:out value="${a.prenom}"/></td>
                        <td><c:out value="${a.mention}"/></td>
                        <td><c:out value="${a.parcours}"/></td>
                        <td>
                            <span class="badge ${a.admis ? 'badge-actif' : 'badge-inactif'}">
                                <c:choose>
                                    <c:when test="${a.admis}">Admis</c:when>
                                    <c:otherwise>Non admis</c:otherwise>
                                </c:choose>
                            </span>
                        </td>
                        <td>
                            <div class="actions">
                                <form method="post" action="${pageContext.request.contextPath}/admin/liste-admis">
                                    <input type="hidden" name="csrf" value="${csrf}">
                                    <input type="hidden" name="action" value="basculer">
                                    <input type="hidden" name="numeroBacc" value="<c:out value='${a.numeroBacc}'/>">
                                    <input type="hidden" name="niveau" value="<c:out value='${a.niveau}'/>">
                                    <input type="hidden" name="mention" value="<c:out value='${a.mention}'/>">
                                    <input type="hidden" name="parcours" value="<c:out value='${a.parcours}'/>">
                                    <button class="bouton-lien" type="submit">
                                        <c:choose>
                                            <c:when test="${a.admis}">Interdire</c:when>
                                            <c:otherwise>Autoriser</c:otherwise>
                                        </c:choose>
                                    </button>
                                </form>
                                <form method="post" action="${pageContext.request.contextPath}/admin/liste-admis">
                                    <input type="hidden" name="csrf" value="${csrf}">
                                    <input type="hidden" name="action" value="supprimer">
                                    <input type="hidden" name="numeroBacc" value="<c:out value='${a.numeroBacc}'/>">
                                    <input type="hidden" name="niveau" value="<c:out value='${a.niveau}'/>">
                                    <input type="hidden" name="mention" value="<c:out value='${a.mention}'/>">
                                    <input type="hidden" name="parcours" value="<c:out value='${a.parcours}'/>">
                                    <button class="bouton-lien danger" type="submit">Supprimer</button>
                                </form>
                            </div>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty etudiants}">
                    <tr><td colspan="7">Aucun étudiant autorisé trouvé.</td></tr>
                </c:if>
                </tbody>
            </table>
        </div>
    </section>
</main>
</body>
</html>
