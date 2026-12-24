<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Modifier un inscrit — Administration</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin-inscrits.css">
</head>
<body>
<%@ include file="fragments/entete.jsp" %>
<div class="page-head">
    <div><h1>Modifier un inscrit — ${niveau}</h1><p>Les champs marqués d’un <span class="required">*</span> sont obligatoires.</p></div>
    <a class="btn" href="${pageContext.request.contextPath}/admin/inscrits?niveau=${niveau}">Retour</a>
  </div>

  <form method="post" action="${pageContext.request.contextPath}/admin/inscrits" class="panel">
    <input type="hidden" name="csrf" value="<c:out value='${csrf}'/>">
    <input type="hidden" name="niveau" value="${niveau}">
    <input type="hidden" name="action" value="modifier">
        <input type="hidden" name="numeroInscription" value="<c:out value='${form.numeroInscription}'/>">
    <div class="form-grid">
      <fieldset><legend>État civil</legend>
        <div class="field"><label for="nom">Nom <span class="required">*</span></label><input id="nom" name="nom" value="<c:out value='${form.nom}'/>" required></div>
        <div class="field"><label for="prenom">Prénom <span class="required">*</span></label><input id="prenom" name="prenom" value="<c:out value='${form.prenom}'/>" required></div>
        <div class="field"><label for="dateNaissance">Date de naissance <span class="required">*</span></label><input id="dateNaissance" name="dateNaissance" type="date" value="<c:out value='${form.dateNaissance}'/>" required></div>
        <div class="field"><label for="lieuNaissance">Lieu de naissance <span class="required">*</span></label><input id="lieuNaissance" name="lieuNaissance" value="<c:out value='${form.lieuNaissance}'/>" required></div>
        <div class="field"><label for="nationalite">Nationalité <span class="required">*</span></label><input id="nationalite" name="nationalite" value="<c:out value='${form.nationalite}'/>" required></div>
        <div class="field"><label for="sexe">Sexe <span class="required">*</span></label>
          <select id="sexe" name="sexe" required><option value="">Choisir</option>
            <option value="Masculin" ${form.sexe == 'Masculin' ? 'selected' : ''}>Masculin</option>
            <option value="Feminin" ${form.sexe == 'Feminin' ? 'selected' : ''}>Féminin</option></select>
        </div>
      </fieldset>
      <fieldset><legend>Inscription</legend>
        <div class="field"><label for="mention">Mention <span class="required">*</span></label>
          <c:choose>
            <c:when test="${not empty mentions}">
              <select id="mention" name="mention" required><option value="">Choisir</option>
                <c:forEach var="m" items="${mentions}"><option value="<c:out value='${m}'/>" ${m == form.mention ? 'selected' : ''}><c:out value="${m}"/></option></c:forEach>
              </select>
            </c:when>
            <c:otherwise><input id="mention" name="mention" value="<c:out value='${form.mention}'/>" required></c:otherwise>
          </c:choose>
        </div>
        <div class="field"><label for="parcours">Parcours <span class="required">*</span></label><input id="parcours" name="parcours" value="<c:out value='${form.parcours}'/>" required></div>
        <div class="field"><label for="anneeUniv">Année universitaire <span class="required">*</span></label><input id="anneeUniv" name="anneeUniv" placeholder="2026-2027" value="<c:out value='${form.anneeUniv}'/>" required></div>
        <div class="field"><label for="statutInscription">Statut</label>
          <select id="statutInscription" name="statutInscription">
            <option value="Inscrit" ${form.statutInscription == 'Inscrit' or empty form.statutInscription ? 'selected' : ''}>Inscrit</option>
            <option value="En attente" ${form.statutInscription == 'En attente' ? 'selected' : ''}>En attente</option>
            <option value="Annule" ${form.statutInscription == 'Annule' ? 'selected' : ''}>Annulé</option>
            <option value="Transfere" ${form.statutInscription == 'Transfere' ? 'selected' : ''}>Transféré</option>
          </select>
        </div>
      </fieldset>
      <fieldset><legend>Baccalauréat</legend>
        <div class="field"><label for="numeroBacc">N° de baccalauréat</label><input id="numeroBacc" name="numeroBacc" value="<c:out value='${form.numeroBacc}'/>"></div>
        <div class="field"><label for="anneeBacc">Année</label><input id="anneeBacc" name="anneeBacc" type="number" min="1950" max="2100" value="<c:out value='${form.anneeBacc}'/>"></div>
      </fieldset>
      <c:if test="${niveau == 'M1'}">
        <fieldset><legend>Licence (Master 1)</legend>
          <div class="field"><label for="licence">Licence obtenue <span class="required">*</span></label><input id="licence" name="licence" value="<c:out value='${form.licence}'/>" required></div>
          <div class="field"><label for="anneeLicence">Année</label><input id="anneeLicence" name="anneeLicence" type="number" min="1950" max="2100" value="<c:out value='${form.anneeLicence}'/>"></div>
        </fieldset>
      </c:if>
      <fieldset><legend>Coordonnées</legend>
        <div class="field"><label for="adresse">Adresse</label><input id="adresse" name="adresse" value="<c:out value='${form.adresse}'/>"></div>
        <div class="field"><label for="cin">CIN</label><input id="cin" name="cin" value="<c:out value='${form.cin}'/>"></div>
        <div class="field"><label for="email">E-mail</label><input id="email" name="email" type="email" value="<c:out value='${form.email}'/>"></div>
        <div class="field"><label for="telephone">Téléphone</label><input id="telephone" name="telephone" value="<c:out value='${form.telephone}'/>"></div>
      </fieldset>
    </div>
    <div class="actions"><button class="btn primary" type="submit">Enregistrer</button>
      <a class="btn link" href="${pageContext.request.contextPath}/admin/inscrits?niveau=${niveau}">Annuler</a></div>
  </form>
<%@ include file="fragments/pied.jsp" %>
</body>
</html>
