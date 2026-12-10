<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Ajouter un inscrit — ${niveau}</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/admission.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin-inscrits.css">
</head>
<body>
<main class="container">
  <nav class="admin-nav">
    <div class="admin-nav-brand">Scolarité — Administration</div>
    <div class="admin-nav-links">
      <a class="nav-pill" href="${pageContext.request.contextPath}/admin/inscrits?niveau=${niveau}">← Retour à la liste</a>
    </div>
  </nav>

  <header>
    <h1>Ajouter un inscrit — <c:out value="${niveau}"/></h1>
    <p>Remplissez les informations ci-dessous pour enregistrer un nouvel étudiant.</p>
  </header>

  <c:if test="${not empty erreur}"><p role="alert"><c:out value="${erreur}"/></p></c:if>

  <section class="carte">
    <form method="post" action="${pageContext.request.contextPath}/admin/inscrits">
      <input type="hidden" name="csrf" value="<c:out value='${csrf}'/>">
      <input type="hidden" name="niveau" value="${niveau}">
      <input type="hidden" name="action" value="ajouter">

      <div class="form-grid">
        <div class="form-section">1. État civil et Identité</div>

        <p>
          <label for="nom">Nom *</label>
          <input id="nom" name="nom" value="<c:out value='${form.nom}'/>" required>
        </p>
        <p>
          <label for="prenom">Prénom *</label>
          <input id="prenom" name="prenom" value="<c:out value='${form.prenom}'/>" required>
        </p>
        <p>
          <label for="dateNaissance">Date de naissance *</label>
          <input id="dateNaissance" name="dateNaissance" type="date" value="<c:out value='${form.dateNaissance}'/>" required>
        </p>
        <p>
          <label for="lieuNaissance">Lieu de naissance *</label>
          <input id="lieuNaissance" name="lieuNaissance" value="<c:out value='${form.lieuNaissance}'/>" required>
        </p>
        <p>
          <label for="nationalite">Nationalité *</label>
          <input id="nationalite" name="nationalite" value="<c:out value='${form.nationalite}'/>" required>
        </p>
        <p>
          <label for="sexe">Sexe *</label>
          <select id="sexe" name="sexe" required>
            <option value="">Choisir</option>
            <option value="Masculin" ${form.sexe == 'Masculin' ? 'selected' : ''}>Masculin</option>
            <option value="Feminin" ${form.sexe == 'Feminin' ? 'selected' : ''}>Féminin</option>
          </select>
        </p>

        <div class="form-section">2. Cursus et Orientation</div>

        <p>
          <label for="mention">Mention *</label>
          <c:choose>
            <c:when test="${not empty mentions}">
              <select id="mention" name="mention" required>
                <option value="">Choisir</option>
                <c:forEach var="m" items="${mentions}">
                  <option value="<c:out value='${m}'/>" ${m == form.mention ? 'selected' : ''}><c:out value="${m}"/></option>
                </c:forEach>
              </select>
            </c:when>
            <c:otherwise>
              <input id="mention" name="mention" value="<c:out value='${form.mention}'/>" placeholder="Ex: Informatique" required>
            </c:otherwise>
          </c:choose>
        </p>
        <p>
          <label for="parcours">Parcours *</label>
          <input id="parcours" name="parcours" value="<c:out value='${form.parcours}'/>" placeholder="Ex: Génie Logiciel" required>
        </p>
        <p>
          <label for="anneeUniv">Année universitaire *</label>
          <input id="anneeUniv" name="anneeUniv" placeholder="2026-2027" value="<c:out value='${form.anneeUniv}'/>" required>
        </p>
        <p>
          <label for="statutInscription">Statut initial</label>
          <select id="statutInscription" name="statutInscription">
            <option value="Inscrit" ${form.statutInscription == 'Inscrit' or empty form.statutInscription ? 'selected' : ''}>Inscrit</option>
            <option value="En attente" ${form.statutInscription == 'En attente' ? 'selected' : ''}>En attente</option>
            <option value="Annule" ${form.statutInscription == 'Annule' ? 'selected' : ''}>Annulé</option>
            <option value="Transfere" ${form.statutInscription == 'Transfere' ? 'selected' : ''}>Transféré</option>
          </select>
        </p>

        <div class="form-section">3. Origine & Baccalauréat</div>

        <p>
          <label for="numeroBacc">Numéro du baccalauréat</label>
          <input id="numeroBacc" name="numeroBacc" value="<c:out value='${form.numeroBacc}'/>">
        </p>
        <p>
          <label for="anneeBacc">Année du baccalauréat</label>
          <input id="anneeBacc" name="anneeBacc" type="number" min="1950" max="2100" value="<c:out value='${form.anneeBacc}'/>">
        </p>

        <c:if test="${niveau == 'M1'}">
          <div class="form-section">4. Diplôme antérieur (Master 1)</div>
          <p>
            <label for="licence">Licence obtenue</label>
            <input id="licence" name="licence" value="<c:out value='${form.licence}'/>">
          </p>
          <p>
            <label for="anneeLicence">Année d'obtention de la licence</label>
            <input id="anneeLicence" name="anneeLicence" type="number" min="1950" max="2100" value="<c:out value='${form.anneeLicence}'/>">
          </p>
        </c:if>

        <div class="form-section">5. Coordonnées</div>

        <p>
          <label for="adresse">Adresse</label>
          <input id="adresse" name="adresse" value="<c:out value='${form.adresse}'/>">
        </p>
        <p>
          <label for="cin">CIN</label>
          <input id="cin" name="cin" value="<c:out value='${form.cin}'/>">
        </p>
        <p>
          <label for="email">E-mail</label>
          <input id="email" name="email" type="email" value="<c:out value='${form.email}'/>">
        </p>
        <p>
          <label for="telephone">Téléphone</label>
          <input id="telephone" name="telephone" value="<c:out value='${form.telephone}'/>">
        </p>

        <div class="form-section" style="grid-column:span 2; margin-top:24px; border:none; display:flex; gap:12px; justify-content:flex-end;">
          <a class="bouton" style="background:#64748b;" href="${pageContext.request.contextPath}/admin/inscrits?niveau=${niveau}">Annuler</a>
          <button type="submit">Enregistrer l'étudiant</button>
        </div>
      </div>
    </form>
  </section>
</main>
</body>
</html>
