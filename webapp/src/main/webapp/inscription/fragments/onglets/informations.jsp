<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<h2>Mes informations</h2>
<p class="m">Ces informations viennent de votre préinscription. Vérifiez-les : en cas d’erreur ou de champ vide, utilisez « Corriger » ; la modification est transmise à la scolarité pour vérification. La mention et le parcours définissent votre filière et ne sont pas modifiables.</p>

<c:if test="${not empty corrections}">
<div class="sec">
  <h3>Mes demandes de correction</h3>
  <c:forEach var="c" items="${corrections}">
    <div>
      <b><c:out value="${c.libelleChamp}"/></b> :
      <c:out value="${c.nouvelleValeur}"/>
      <c:choose>
        <c:when test="${c.statut == 'Validée'}"><span class="bd ok">Validée</span></c:when>
        <c:when test="${c.statut == 'Refusée'}"><span class="bd err">Refusée</span></c:when>
        <c:otherwise><span class="bd warn">En attente</span></c:otherwise>
      </c:choose>
      <c:if test="${not empty c.motif}">
        <span class="m">· <c:out value="${c.motif}"/></span>
      </c:if>
      <span class="m">· <c:out value="${c.dateAffichage}"/></span>
    </div>
  </c:forEach>
</div>
</c:if>

<c:set var="m1vu" value="false"/>
<div class="champs">
<c:forEach var="ch" items="${champs}">
  <c:if test="${ch.key == 'nom'}"><h3 class="rubrique">Identité personnelle</h3></c:if>
  <c:if test="${ch.key == 'adresse'}"><h3 class="rubrique">Coordonnées</h3></c:if>
  <c:if test="${ch.key == 'mention'}">
    <h3 class="rubrique">Informations académiques</h3>
    <div class="champ"><div class="champ-h"><span class="m">Numéro de baccalauréat</span></div><div class="champ-v"><b><c:out value="${dossier.numeroBacc}"/></b></div></div>
    <div class="champ"><div class="champ-h"><span class="m">Niveau d’inscription</span></div><div class="champ-v"><b><c:out value="${dossier.niveau}"/></b></div></div>
  </c:if>
  <c:if test="${ch.m1 and not m1vu}"><h3 class="rubrique">Diplôme de licence</h3><c:set var="m1vu" value="true"/></c:if>
  <div class="champ">
    <div class="champ-h">
      <span class="m"><c:out value="${ch.label}"/><c:if test="${ch.requis}"> · obligatoire</c:if></span>
      <c:if test="${ch.manquant and not ch.vide}"><span class="bd err">À rectifier</span></c:if>
    </div>
    <div class="champ-v">
      <c:choose>
        <c:when test="${ch.vide}"><b class="${ch.requis ? 'vide' : 'opt'}">Non renseigné</b></c:when>
        <c:otherwise><b><c:out value="${ch.affichage}"/></b></c:otherwise>
      </c:choose>
    </div>
    <c:if test="${ch.modifiable and not dossier.soumis}">
      <details>
        <summary>${ch.vide ? 'Renseigner' : 'Corriger'}</summary>
        <form method="post" action="<c:url value='/inscription/espace/informations'/>">
          <input type="hidden" name="csrf" value="<c:out value='${csrf}'/>">
          <input type="hidden" name="filiere" value="<c:out value='${cle}'/>">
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
          <button class="s p" style="margin-top:.8rem">Envoyer la correction</button>
        </form>
      </details>
    </c:if>
  </div>
</c:forEach>
</div>
<c:if test="${not dossier.soumis}">
<div class="sec">
  <c:choose>
    <c:when test="${dossier.infosConfirmees}"><span class="bd ok">Validées</span></c:when>
    <c:when test="${not etat.infosCompletes}"><p>Complétez les champs en rouge avant de confirmer.</p><button class="p" disabled>Je confirme ces informations</button></c:when>
    <c:otherwise>
      <form method="post" action="<c:url value='/inscription/espace/informations'/>">
        <input type="hidden" name="csrf" value="<c:out value='${csrf}'/>">
        <input type="hidden" name="filiere" value="<c:out value='${cle}'/>">
        <input type="hidden" name="action" value="confirmer">
        <button class="p">Je confirme que ces informations sont exactes</button>
      </form>
    </c:otherwise>
  </c:choose>
</div>
</c:if>
