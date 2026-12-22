<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Modifier un inscrit — ${niveau}</title>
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
    <div class="step done"><span class="point">✓</span> Consultation</div>
    <div class="step active"><span class="point">3</span> Modification</div>
  </div>

  <div class="grid-2">
    <section class="card">
      <span class="badge inscription">Inscription</span>
      <h1>Modifier un inscrit — ${niveau}</h1>
      <p class="m">Modifiez les informations puis enregistrez. Le numéro d’inscription reste inchangé.</p>
      <c:if test="${not empty erreur}"><p class="note err"><c:out value="${erreur}"/></p></c:if>

      <form method="post" action="${pageContext.request.contextPath}/admin/inscrits">
        <input type="hidden" name="csrf" value="<c:out value='${csrf}'/>">
        <input type="hidden" name="niveau" value="${niveau}">
        <input type="hidden" name="action" value="modifier">
        <input type="hidden" name="numeroInscription" value="<c:out value='${form.numeroInscription}'/>">
        <div class="form-grid">
          <fieldset>
            <legend>1. État civil</legend>
            <div class="grille-champs">
              <div class="champ"><label for="nom">Nom <span class="required">*</span></label><input id="nom" name="nom" value="<c:out value='${form.nom}'/>" required></div>
              <div class="champ"><label for="prenom">Prénom <span class="required">*</span></label><input id="prenom" name="prenom" value="<c:out value='${form.prenom}'/>" required></div>
              <div class="champ"><label for="dateNaissance">Date de naissance <span class="required">*</span></label><input id="dateNaissance" name="dateNaissance" type="date" value="<c:out value='${form.dateNaissance}'/>" required></div>
              <div class="champ"><label for="lieuNaissance">Lieu de naissance <span class="required">*</span></label><input id="lieuNaissance" name="lieuNaissance" value="<c:out value='${form.lieuNaissance}'/>" required></div>
              <div class="champ"><label for="nationalite">Nationalité <span class="required">*</span></label><input id="nationalite" name="nationalite" value="<c:out value='${form.nationalite}'/>" required></div>
              <div class="champ"><label for="sexe">Sexe <span class="required">*</span></label>
                <select id="sexe" name="sexe" required>
                  <option value="">Choisir</option>
                  <option value="Masculin" ${form.sexe == 'Masculin' ? 'selected' : ''}>Masculin</option>
                  <option value="Feminin" ${form.sexe == 'Feminin' ? 'selected' : ''}>Féminin</option>
                </select>
              </div>
            </div>
          </fieldset>
          <fieldset>
            <legend>2. Inscription</legend>
            <div class="grille-champs">
              <div class="champ"><label for="mention">Mention <span class="required">*</span></label>
                <c:choose>
                  <c:when test="${not empty mentions}">
                    <select id="mention" name="mention" required>
                      <option value="">Choisir</option>
                      <c:forEach var="m" items="${mentions}">
                        <option value="<c:out value='${m}'/>" ${m == form.mention ? 'selected' : ''}><c:out value="${m}"/></option>
                      </c:forEach>
                    </select>
                  </c:when>
                  <c:otherwise><input id="mention" name="mention" value="<c:out value='${form.mention}'/>" required></c:otherwise>
                </c:choose>
              </div>
              <div class="champ"><label for="parcours">Parcours <span class="required">*</span></label><input id="parcours" name="parcours" value="<c:out value='${form.parcours}'/>" required></div>
              <div class="champ"><label for="anneeUniv">Année universitaire <span class="required">*</span></label><input id="anneeUniv" name="anneeUniv" placeholder="2026-2027" value="<c:out value='${form.anneeUniv}'/>" required></div>
              <div class="champ"><label for="statutInscription">Statut</label>
                <select id="statutInscription" name="statutInscription">
                  <option value="Inscrit" ${form.statutInscription == 'Inscrit' or empty form.statutInscription ? 'selected' : ''}>Inscrit</option>
                  <option value="En attente" ${form.statutInscription == 'En attente' ? 'selected' : ''}>En attente</option>
                  <option value="Annule" ${form.statutInscription == 'Annule' ? 'selected' : ''}>Annulé</option>
                  <option value="Transfere" ${form.statutInscription == 'Transfere' ? 'selected' : ''}>Transféré</option>
                </select>
              </div>
            </div>
          </fieldset>
          <fieldset>
            <legend>3. Baccalauréat</legend>
            <div class="grille-champs">
              <div class="champ"><label for="numeroBacc">Numéro du baccalauréat</label><input id="numeroBacc" name="numeroBacc" value="<c:out value='${form.numeroBacc}'/>"></div>
              <div class="champ"><label for="anneeBacc">Année du baccalauréat</label><input id="anneeBacc" name="anneeBacc" type="number" min="1950" max="2100" value="<c:out value='${form.anneeBacc}'/>"></div>
            </div>
          </fieldset>
          <c:if test="${niveau == 'M1'}">
            <fieldset>
              <legend>4. Licence (Master 1)</legend>
              <div class="grille-champs">
                <div class="champ"><label for="licence">Licence obtenue <span class="required">*</span></label><input id="licence" name="licence" value="<c:out value='${form.licence}'/>" required></div>
                <div class="champ"><label for="anneeLicence">Année d’obtention</label><input id="anneeLicence" name="anneeLicence" type="number" min="1950" max="2100" value="<c:out value='${form.anneeLicence}'/>"></div>
              </div>
            </fieldset>
          </c:if>
          <fieldset>
            <legend>${niveau == 'M1' ? '5' : '4'}. Coordonnées</legend>
            <div class="grille-champs">
              <div class="champ"><label for="adresse">Adresse</label><input id="adresse" name="adresse" value="<c:out value='${form.adresse}'/>"></div>
              <div class="champ"><label for="cin">CIN</label><input id="cin" name="cin" value="<c:out value='${form.cin}'/>"></div>
              <div class="champ"><label for="email">E-mail</label><input id="email" name="email" type="email" value="<c:out value='${form.email}'/>"></div>
              <div class="champ"><label for="telephone">Téléphone</label><input id="telephone" name="telephone" value="<c:out value='${form.telephone}'/>"></div>
            </div>
          </fieldset>
        </div>
        <div class="actions-row">
          <button class="btn primary" type="submit">Enregistrer les modifications</button>
          <a class="btn secondary" href="${pageContext.request.contextPath}/admin/inscrits?niveau=${niveau}">Retour à la liste</a>
        </div>
      </form>
    </section>

    <aside class="card recap">
      <h2>Fiche récapitulative</h2>
      <div class="recap-ligne"><span>Numéro d’inscription</span><span><c:out value="${form.numeroInscription}"/></span></div>
      <div class="recap-ligne"><span>Démarche</span><span><span class="badge inscription">Inscription</span></span></div>
      <div class="recap-ligne"><span>Niveau</span><span><c:out value="${niveau}"/></span></div>
      <div class="recap-ligne"><span>Étape</span><span>Modification</span></div>
      <div class="assistance">Le numéro d’inscription est la clé de référence : il ne peut pas être modifié. Vérifiez les champs avant d’enregistrer.</div>
    </aside>
  </div>
</main>
</body>
</html>
