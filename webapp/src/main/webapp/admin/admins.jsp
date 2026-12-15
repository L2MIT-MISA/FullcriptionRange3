<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Gestion des administrateurs — Scolarité</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admission.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin.css">
</head>
<body>
<main class="container">
    <header class="entete-admin">
        <div>
            <h1>Gestion des administrateurs</h1>
            <p>Créez les comptes et gérez leur accès à l’administration.</p>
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
        <h2>Nouvel administrateur</h2>

        <form method="post" action="${pageContext.request.contextPath}/admin/admins">
            <input type="hidden" name="csrf" value="${csrf}">
            <input type="hidden" name="action" value="creer">

            <div class="grille-champs">
                <div class="champ">
                    <label for="identifiant">Identifiant</label>
                    <input type="text" id="identifiant" name="identifiant"
                           value="<c:out value='${param.identifiant}'/>"
                           autocomplete="off" spellcheck="false" required>
                </div>

                <div class="champ">
                    <label for="motDePasse">Mot de passe</label>
                    <input type="password" id="motDePasse" name="motDePasse"
                           minlength="8" autocomplete="new-password" required>
                </div>

                <div class="champ">
                    <label for="nom">Nom</label>
                    <input type="text" id="nom" name="nom"
                           value="<c:out value='${param.nom}'/>" required>
                </div>

                <div class="champ">
                    <label for="mention">Mention</label>
                    <input type="text" id="mention" name="mention"
                           value="<c:out value='${param.mention}'/>" required>
                </div>
            </div>

            <label class="case">
                <input type="checkbox" name="superAdmin" value="true"
                       ${not empty param.superAdmin ? 'checked' : ''}>
                Super administrateur (gère les comptes)
            </label>

            <button type="submit" class="bouton">Créer le compte</button>
        </form>
    </section>

    <section class="carte carte-large">
        <h2>Comptes existants</h2>

        <div class="tableau-wrap">
            <table class="tableau">
                <thead>
                <tr>
                    <th scope="col">Identifiant</th>
                    <th scope="col">Nom</th>
                    <th scope="col">Mention</th>
                    <th scope="col">Rôle</th>
                    <th scope="col">État</th>
                    <th scope="col">Actions</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="compte" items="${administrateurs}">
                    <tr>
                        <td><c:out value="${compte.identifiant}"/></td>
                        <td><c:out value="${compte.nom}"/></td>
                        <td><c:out value="${compte.mention}"/></td>
                        <td>
                            <span class="badge ${compte.superAdmin ? 'badge-super' : 'badge-admin'}">
                                <c:choose>
                                    <c:when test="${compte.superAdmin}">Super admin</c:when>
                                    <c:otherwise>Admin</c:otherwise>
                                </c:choose>
                            </span>
                        </td>
                        <td>
                            <span class="badge ${compte.actif ? 'badge-actif' : 'badge-inactif'}">
                                <c:choose>
                                    <c:when test="${compte.actif}">Actif</c:when>
                                    <c:otherwise>Inactif</c:otherwise>
                                </c:choose>
                            </span>
                        </td>
                        <td>
                            <div class="actions">
                                <c:choose>
                                    <c:when test="${compte.actif and compte.id != sessionScope.admin.id}">
                                        <form method="post" action="${pageContext.request.contextPath}/admin/admins">
                                            <input type="hidden" name="csrf" value="${csrf}">
                                            <input type="hidden" name="action" value="desactiver">
                                            <input type="hidden" name="id" value="${compte.id}">
                                            <button type="submit" class="bouton-lien danger">Désactiver</button>
                                        </form>
                                    </c:when>
                                    <c:when test="${not compte.actif}">
                                        <form method="post" action="${pageContext.request.contextPath}/admin/admins">
                                            <input type="hidden" name="csrf" value="${csrf}">
                                            <input type="hidden" name="action" value="activer">
                                            <input type="hidden" name="id" value="${compte.id}">
                                            <button type="submit" class="bouton-lien">Activer</button>
                                        </form>
                                    </c:when>
                                    <c:otherwise>
                                        <span class="note">Compte connecté</span>
                                    </c:otherwise>
                                </c:choose>

                                <details class="reinit">
                                    <summary>Réinitialiser</summary>
                                    <form method="post" action="${pageContext.request.contextPath}/admin/admins">
                                        <input type="hidden" name="csrf" value="${csrf}">
                                        <input type="hidden" name="action" value="reinitialiser">
                                        <input type="hidden" name="id" value="${compte.id}">
                                        <input type="password" name="motDePasse" minlength="8"
                                               autocomplete="new-password" aria-label="Nouveau mot de passe"
                                               placeholder="Nouveau mot de passe" required>
                                        <button type="submit" class="bouton-lien">Enregistrer</button>
                                    </form>
                                </details>
                            </div>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </div>
    </section>
</main>
</body>
</html>
