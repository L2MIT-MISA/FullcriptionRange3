<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:url var="url" value="/inscription"/>
<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1, viewport-fit=cover">
<title>Inscription-Faculté des Sciences, Université d’Antananarivo</title>


</head>
<body>

<header>
  <div>Université d’Antananarivo<small>Faculté des Sciences - Inscription administrative</small></div>
  <c:if test="${vue == 'espace'}">
    <form method="post" action="${url}">
      <input type="hidden" name="csrf" value="<c:out value='${csrf}'/>">
      <input type="hidden" name="action" value="deconnexion">
      <button>Quitter</button>
    </form>
  </c:if>
</header>

<c:choose>

<%--CONNEXION--%>
<c:when test="${vue == 'connexion'}">
<div>
  <div>
    <h1>Reprenez votre inscription quand vous voulez.</h1>
    <p>Vos informations de préinscription sont déjà enregistrées. Votre espace conserve tout ce que vous faites : vous pouvez compléter votre dossier en plusieurs jours et le soumettre quand il est complet.</p>
    <ol>
      <li>Vérifier et confirmer mes informations</li>
      <li>Consulter les modalités de paiement</li>
      <li>Déposer mes pièces justificatives</li>
      <li>Soumettre mon dossier complet</li>
    </ol>
  </div>
  <div>
    <h2>Accéder à mon espace</h2>
    <c:if test="${not empty flashErr}"><div role="alert"><c:out value="${flashErr}"/></div></c:if>
    <form method="post" action="${url}">
      <input type="hidden" name="csrf" value="<c:out value='${csrf}'/>">
      <input type="hidden" name="action" value="connexion">
      <fieldset>
        <legend>Niveau d’inscription</legend>
        <label><input type="radio" name="niveau" value="L1" required ${niveauChoisi == 'L1' ? 'checked' : ''}><span><b>Licence 1 (L1)</b><small>Première année de licence</small></span></label>
        <label><input type="radio" name="niveau" value="M1" ${niveauChoisi == 'M1' ? 'checked' : ''}><span><b>Master 1 (M1)</b><small>Avec le détail de votre diplôme de licence</small></span></label>
      </fieldset>
      <label for="bac">Numéro de baccalauréat</label>
      <input id="bac" name="numeroBacc" autocomplete="off" required maxlength="50">
      <button>Ouvrir mon espace</button>
    </form>
  </div>
</div>
</c:when>

<%--ESPACE ÉTUDIANT--%>
<c:otherwise>

<div><div>
  <p>Baccalauréat <c:out value="${dossier.numeroBacc}"/> · <c:out value="${dossier.niveau}"/></p>
  <h1><c:out value="${dossier.valeurs['nom']}"/> <c:out value="${dossier.valeurs['prenom']}"/></h1>
  <c:choose>
    <c:when test="${dossier.soumis}"><span>Dossier soumis</span></c:when>
    <c:when test="${etat.complet}"><span>Dossier complet</span></c:when>
    <c:otherwise><span>Dossier incomplet</span></c:otherwise>
  </c:choose>
  <c:if test="${not dossier.soumis}">
    <div><i></i></div>
    <p>Dossier rempli à ${etat.pourcentage} %</p>
    <div>
      <c:choose>
        <c:when test="${not etat.infosCompletes}"><b>Complétez vos informations</b><a href="${url}?section=infos">Compléter</a></c:when>
        <c:when test="${not etat.infosConfirmees}"><b>Confirmez vos informations</b><a href="${url}?section=infos">Vérifier et confirmer</a></c:when>
        <c:when test="${not etat.piecesCompletes}"><b><c:out value="${etat.piecesRequises - etat.piecesDeposees}"/> pièce(s) obligatoire(s) à déposer</b><a href="${url}?section=pieces">Déposer mes pièces</a></c:when>
        <c:otherwise><b>Tout est prêt : vous pouvez soumettre</b><a href="${url}?section=suivi">Aller à la soumission</a></c:otherwise>
      </c:choose>
    </div>
  </c:if>
</div></div>

<main>
<nav aria-label="Sections">
  <a href="${url}?section=suivi" aria-current="${section == 'suivi' ? 'page' : 'false'}">Suivi</a>
  <a href="${url}?section=infos" aria-current="${section == 'infos' ? 'page' : 'false'}">Informations</a>
  <a href="${url}?section=paiement" aria-current="${section == 'paiement' ? 'page' : 'false'}">Paiement</a>
  <a href="${url}?section=pieces" aria-current="${section == 'pieces' ? 'page' : 'false'}">Pièces</a>
</nav>

<c:if test="${not empty flashOk}"><div role="status"><c:out value="${flashOk}"/></div></c:if>
<c:if test="${not empty flashErr}"><div role="alert"><c:out value="${flashErr}"/></div></c:if>

<c:choose>

<%--SUIVI --%>
<c:when test="${section == 'suivi'}">
  <h2>Suivi de mon dossier</h2>
  <c:if test="${dossier.soumis}">
    <div>Votre dossier a été soumis.
      Numéro d’inscription : <b><c:out value="${dossier.numeroInscription}"/></b>.
      Il est maintenant en attente de validation par la scolarité.</div>
  </c:if>
  <div>
    <div><div><b>Informations personnelles</b><br>
      <c:choose><c:when test="${etat.infosCompletes}"><span>Complètes</span></c:when><c:otherwise><span>Incomplètes</span></c:otherwise></c:choose>
      <c:choose><c:when test="${etat.infosConfirmees}"><span>Confirmées</span></c:when><c:otherwise><span>Non confirmées</span></c:otherwise></c:choose>
      <c:if test="${not empty etat.champsManquants}"><div>À compléter :
        <c:forEach var="m" items="${etat.champsManquants}" varStatus="st"><c:out value="${m}"/><c:if test="${not st.last}">, </c:if></c:forEach></div></c:if></div>
      <c:if test="${not dossier.soumis}"><a href="${url}?section=infos">Ouvrir</a></c:if></div>
    <div><div><b>Paiement des droits</b><br><span>Vérifié par la scolarité</span>
      <div>Affichage seulement : le paiement n’est pas géré dans ce formulaire.</div></div>
      <a href="${url}?section=paiement">Voir</a></div>
    <div><div><b>Pièces justificatives</b><br>
      <c:choose><c:when test="${etat.piecesCompletes}"><span>Complètes</span></c:when><c:otherwise><span>Incomplètes</span></c:otherwise></c:choose>
      <span><c:out value="${etat.piecesDeposees}"/> sur <c:out value="${etat.piecesRequises}"/> pièces obligatoires déposées</span>
      <c:if test="${not empty etat.piecesManquantes}"><div>Manquantes :
        <c:forEach var="m" items="${etat.piecesManquantes}" varStatus="st"><c:out value="${m}"/><c:if test="${not st.last}">, </c:if></c:forEach></div></c:if></div>
      <c:if test="${not dossier.soumis}"><a href="${url}?section=pieces">Ouvrir</a></c:if></div>
  </div>

  <c:if test="${not dossier.soumis}">
  <div>
    <h3>Soumission du dossier</h3>
    <c:choose>
      <c:when test="${etat.complet}">
        <p>Votre dossier est complet. Après la soumission, vous ne pourrez plus le modifier.</p>
        <form method="post" action="${url}">
          <input type="hidden" name="csrf" value="<c:out value='${csrf}'/>">
          <input type="hidden" name="action" value="soumettre">
          <div><input type="checkbox" id="cert" name="certifie" required>
            <label for="cert">Je certifie que les informations et les pièces transmises sont exactes.</label></div>
          <button>Soumettre mon dossier</button>
        </form>
      </c:when>
      <c:otherwise>
        <p>La soumission est disponible quand les informations sont complètes et confirmées, et que toutes les pièces obligatoires sont déposées. Vous pouvez quitter et reprendre plus tard : tout est conservé dans votre espace.</p>
        <button disabled>Soumettre mon dossier</button>
      </c:otherwise>
    </c:choose>
  </div>
  </c:if>
</c:when>

<%-- INFORMATIONS --%>
<c:when test="${section == 'infos'}">
  <h2>Mes informations</h2>
  <p>Ces informations viennent de votre préinscription. Vérifiez-les : en cas d’erreur ou de champ vide, utilisez « Corriger » ; la modification est transmise à la scolarité pour vérification.</p>
  <div>
    <div><div><span>Numéro de baccalauréat</span><br><b><c:out value="${dossier.numeroBacc}"/></b></div></div>
    <div><div><span>Niveau d’inscription</span><br><b><c:out value="${dossier.niveau}"/></b></div></div>
  </div>
  <c:set var="m1vu" value="false"/>
  <div>
  <c:forEach var="ch" items="${champs}">
    <c:if test="${ch.m1 and not m1vu}">
      <h3>Diplôme de licence</h3><c:set var="m1vu" value="true"/>
    </c:if>
    <div>
      <div><span><c:out value="${ch.label}"/><c:if test="${ch.requis}"> · obligatoire</c:if></span><br>
        <c:choose>
          <c:when test="${ch.vide}"><b>Non renseigné</b></c:when>
          <c:otherwise><b><c:out value="${ch.affichage}"/></b></c:otherwise>
        </c:choose>
        <c:if test="${ch.manquant and not ch.vide}"><span>Valeur à corriger</span></c:if>
      </div>
      <c:if test="${not dossier.soumis}">
      <details>
        <summary>${ch.vide ? 'Renseigner' : 'Corriger'}</summary>
        <form method="post" action="${url}">
          <input type="hidden" name="csrf" value="<c:out value='${csrf}'/>">
          <input type="hidden" name="action" value="corriger">
          <input type="hidden" name="champ" value="<c:out value='${ch.key}'/>">
          <label for="v-${ch.key}">Valeur exacte</label>
          <c:choose>
            <c:when test="${ch.type == 'DATE'}"><input type="date" id="v-${ch.key}" name="valeur" value="<c:out value='${ch.valeur}'/>" ${ch.requis ? 'required' : ''}></c:when>
            <c:when test="${ch.type == 'SEXE'}"><select id="v-${ch.key}" name="valeur" required>
                <option value="Masculin" ${ch.valeur == 'Masculin' ? 'selected' : ''}>Masculin</option>
                <option value="Feminin" ${ch.valeur == 'Feminin' ? 'selected' : ''}>Féminin</option></select></c:when>
            <c:when test="${ch.type == 'INT'}"><input type="number" id="v-${ch.key}" name="valeur" min="1950" max="2100" value="<c:out value='${ch.valeur}'/>" ${ch.requis ? 'required' : ''}></c:when>
            <c:when test="${ch.type == 'EMAIL'}"><input type="email" id="v-${ch.key}" name="valeur" maxlength="150" value="<c:out value='${ch.valeur}'/>"></c:when>
            <c:when test="${ch.type == 'TEL'}"><input type="tel" id="v-${ch.key}" name="valeur" maxlength="20" value="<c:out value='${ch.valeur}'/>" ${ch.requis ? 'required' : ''}></c:when>
            <c:otherwise><input type="text" id="v-${ch.key}" name="valeur" maxlength="${ch.max}" value="<c:out value='${ch.valeur}'/>" ${ch.requis ? 'required' : ''}></c:otherwise>
          </c:choose>
          <label for="mo-${ch.key}">Motif (facultatif)</label>
          <input type="text" id="mo-${ch.key}" name="motif" maxlength="200">
          <button>Envoyer la correction</button>
        </form>
      </details>
      </c:if>
    </div>
  </c:forEach>
  </div>

  <c:if test="${not dossier.soumis}">
  <div>
    <c:choose>
      <c:when test="${dossier.infosConfirmees}"><span>Informations confirmées</span></c:when>
      <c:when test="${not etat.infosCompletes}"><p>Complétez les champs en rouge avant de confirmer.</p><button disabled>Je confirme ces informations</button></c:when>
      <c:otherwise>
        <form method="post" action="${url}">
          <input type="hidden" name="csrf" value="<c:out value='${csrf}'/>">
          <input type="hidden" name="action" value="confirmer">
          <button>Je confirme que ces informations sont exactes</button>
        </form>
      </c:otherwise>
    </c:choose>
  </div>
  </c:if>
</c:when>

<%-- PAIEMENT (affichage) --%>
<c:when test="${section == 'paiement'}">
  <h2>Droits d’inscription</h2>
  <p>Cette page est informative. Le paiement n’est ni effectué ni suivi ici : il est vérifié par la scolarité à partir de la quittance que vous déposez dans l’onglet Pièces.</p>
  <div>
    <div><div><span>Nature des frais</span><br><b>Droits d’inscription</b></div></div>
    <div><div><span>Montant exigible</span><br><b>À communiquer par la Faculté</b></div></div>
    <div><div><span>Moyens de paiement acceptés</span><br><b>Caisse ou banque · MVola · Orange Money · Airtel Money</b></div></div>
    <div><div><span>Statut</span><br><span>Vérifié par la scolarité</span></div></div>
  </div>
  <div><a href="${url}?section=pieces">Déposer ma quittance</a></div>
</c:when>

<%-- PIÈCES --%>
<c:otherwise>
  <h2>Pièces justificatives</h2>
  <p>PDF, JPG ou PNG, 5 Mo maximum par pièce. Une pièce déposée reste dans votre espace : vous pouvez en ajouter d’autres plus tard. Elle n’est valide qu’après contrôle par la scolarité.</p>
  <c:if test="${dossier.soumis}"><div>Dossier soumis : les pièces ont été transmises avec votre inscription.</div></c:if>
  <div>
  <c:forEach var="p" items="${pieces}">
    <div>
      <div><b><c:out value="${p.libelle}"/></b> <span>· <c:out value="${p.requis ? 'obligatoire' : 'facultative'}"/></span><br>
        <c:choose>
          <c:when test="${p.depose}">
            <span>Déposée</span>
            <span><c:out value="${p.nomFichier}"/> · <c:out value="${p.tailleKo}"/> Ko · <c:out value="${p.dateDepot}"/></span>
            <a href="${url}?telecharger=${p.code}" target="_blank" rel="noopener">Voir</a>
          </c:when>
          <c:when test="${dossier.soumis}"><span>Transmise</span></c:when>
          <c:otherwise><span>À transmettre</span></c:otherwise>
        </c:choose>
      </div>
      <c:if test="${not dossier.soumis}">
      <form method="post" action="${url}" enctype="multipart/form-data">
        <input type="hidden" name="csrf" value="<c:out value='${csrf}'/>">
        <input type="hidden" name="action" value="upload">
        <input type="hidden" name="code" value="<c:out value='${p.code}'/>">
        <label for="f-${p.code}">${p.depose ? 'Remplacer par une nouvelle version' : 'Choisir un fichier'}</label>
        <input type="file" id="f-${p.code}" name="fichier" accept=".pdf,.jpg,.jpeg,.png,application/pdf,image/jpeg,image/png" required>
        <button>Envoyer</button>
      </form>
      </c:if>
    </div>
  </c:forEach>
  </div>
</c:otherwise>

</c:choose>
</main>
</c:otherwise>
</c:choose>

</body>
</html>
