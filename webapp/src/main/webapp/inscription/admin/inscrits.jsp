<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Liste officielle des inscrits — ${niveau}</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin-inscrits.css">
</head>
<body>
  <header class="topbar">
    <div class="container">
      <div class="brand"><span class="blason">F</span><span>Université d’Antananarivo<small>Faculté des Sciences — Portail d’admission</small></span></div>
      <div class="m">Espace administrateur · Liste officielle des inscrits</div>
    </div>
  </header>

<main class="container">
  <div class="stepper">
    <div class="step done"><span class="point">✓</span> Connexion</div>
    <div class="step active"><span class="point">2</span> Consultation</div>
    <div class="step"><span class="point">3</span> Traitement</div>
  </div>

  <div class="grid-2">
    <section>
      <span class="badge inscription">Inscription</span>
      <h1>Inscrits ${niveau}</h1>
      <p class="m">Liste officielle de la base de la scolarité. Filtrez, consultez une fiche ou ajoutez un étudiant.</p>

      <c:if test="${not empty flashOk}"><p class="note ok"><c:out value="${flashOk}"/></p></c:if>
      <c:if test="${not empty flashErr}"><p class="note err"><c:out value="${flashErr}"/></p></c:if>

      <nav class="tabs" aria-label="Niveau d’inscription">
        <a href="${pageContext.request.contextPath}/admin/inscrits?niveau=L1" ${niveau == 'L1' ? 'aria-current="page"' : ''}>Licence 1</a>
        <a href="${pageContext.request.contextPath}/admin/inscrits?niveau=M1" ${niveau == 'M1' ? 'aria-current="page"' : ''}>Master 1</a>
      </nav>

      <div class="actions-row">
        <a class="btn primary" href="${pageContext.request.contextPath}/admin/inscrits?action=ajouter&amp;niveau=${niveau}">+ Ajouter un inscrit</a>
        <form method="post" action="${pageContext.request.contextPath}/admin/inscrits">
          <input type="hidden" name="csrf" value="<c:out value='${csrf}'/>">
          <input type="hidden" name="niveau" value="${niveau}">
          <input type="hidden" name="action" value="charger_exemples">
          <button class="btn secondary small" type="submit">Charger les exemples</button>
        </form>
        <a class="btn danger small" href="${pageContext.request.contextPath}/admin/inscrits?action=reinitialiser&amp;niveau=${niveau}">Réinitialiser les données fictives</a>
        <form method="post" action="${pageContext.request.contextPath}/admin/logout">
          <input type="hidden" name="csrf" value="<c:out value='${csrf}'/>">
          <button class="btn tertiary small" type="submit">Déconnexion</button>
        </form>
      </div>

      <form class="toolbar" method="get" action="${pageContext.request.contextPath}/admin/inscrits">
        <input type="hidden" name="niveau" value="${niveau}">
        <div class="champ">
          <label for="mention">Mention</label>
          <select id="mention" name="mention">
            <option value="">Toutes les mentions</option>
            <c:forEach var="m" items="${mentions}">
              <option value="<c:out value='${m}'/>" ${m == mentionChoisie ? 'selected' : ''}><c:out value="${m}"/></option>
            </c:forEach>
          </select>
        </div>
        <div class="champ">
          <label for="parcours">Parcours</label>
          <input id="parcours" name="parcours" value="<c:out value='${parcoursChoisi}'/>" placeholder="Ex : Génie logiciel">
        </div>
        <button class="btn secondary" type="submit">Filtrer</button>
      </form>

      <table class="admin-table">
        <thead>
          <tr><th>Numéro</th><th>Étudiant</th><th>Mention / parcours</th><th>Année</th><th>Statut</th><th>Actions</th></tr>
        </thead>
        <tbody>
          <c:forEach var="e" items="${etudiants}">
            <tr>
              <td><strong><c:out value="${e.numeroInscription}"/></strong></td>
              <td><c:out value="${e.nom}"/> <c:out value="${e.prenom}"/></td>
              <td><c:out value="${e.mention}"/><br><span class="m"><c:out value="${e.parcours}"/></span></td>
              <td><c:out value="${e.anneeUniv}"/></td>
              <td>
                <span class="badge ${e.statutInscription == 'Inscrit' ? 'ok' : (e.statutInscription == 'En attente' ? 'info' : 'neu')}">
                  <c:out value="${e.statutInscription}"/>
                </span>
              </td>
              <td>
                <div class="nav-actions">
                  <a class="btn secondary small" href="${pageContext.request.contextPath}/admin/inscrits?action=detail&amp;niveau=${niveau}&amp;id=${e.id}">Voir</a>
                  <a class="btn secondary small" href="${pageContext.request.contextPath}/admin/inscrits?action=modifier&amp;niveau=${niveau}&amp;id=${e.id}">Modifier</a>
                  <form method="post" action="${pageContext.request.contextPath}/admin/inscrits">
                    <input type="hidden" name="csrf" value="<c:out value='${csrf}'/>">
                    <input type="hidden" name="niveau" value="${niveau}">
                    <input type="hidden" name="action" value="supprimer">
                    <input type="hidden" name="id" value="${e.id}">
                    <button class="btn danger small" type="submit">Supprimer</button>
                  </form>
                </div>
              </td>
            </tr>
          </c:forEach>
          <c:if test="${empty etudiants}">
            <tr><td colspan="6">Aucun étudiant trouvé pour ces critères.</td></tr>
          </c:if>
        </tbody>
      </table>
    </section>

    <aside class="card recap">
      <h2>Fiche récapitulative</h2>
      <div class="recap-ligne"><span>Référentiel</span><span>Liste officielle</span></div>
      <div class="recap-ligne"><span>Démarche</span><span><span class="badge inscription">Inscription</span></span></div>
      <div class="recap-ligne"><span>Niveau actif</span><span><c:out value="${niveau}"/></span></div>
      <div class="recap-ligne"><span>Mention filtrée</span><span><c:out value="${mentionChoisie == null ? 'Toutes' : mentionChoisie}"/></span></div>
      <div class="recap-ligne"><span>Parcours filtré</span><span><c:out value="${parcoursChoisi == null ? 'Tous' : parcoursChoisi}"/></span></div>
      <div class="recap-ligne"><span>Résultats affichés</span><span><c:out value="${etudiants != null ? etudiants.size() : 0}"/></span></div>
      <div class="assistance">Les corrections sont enregistrées immédiatement dans la base de la scolarité. Vérifiez le numéro d’inscription avant toute suppression.</div>
    </aside>
  </div>
</main>
</body>
</html>
