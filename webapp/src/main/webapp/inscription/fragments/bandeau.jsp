<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:url var="bInfos" value="/inscription/espace"><c:param name="filiere" value="${cle}"/><c:param name="section" value="informations"/></c:url>
<c:url var="bPieces" value="/inscription/espace"><c:param name="filiere" value="${cle}"/><c:param name="section" value="pieces"/></c:url>
<c:url var="bSuivi" value="/inscription/espace"><c:param name="filiere" value="${cle}"/><c:param name="section" value="suivi"/></c:url>
<c:set var="quittanceDeposee" value="false"/>
<c:forEach var="piece" items="${pieces}">
  <c:if test="${piece.code == 'QUITTANCE' and piece.depose}"><c:set var="quittanceDeposee" value="true"/></c:if>
</c:forEach>
<div class="haut">
  <div class="id">
    <h1><c:out value="${dossier.valeurs['nom']}"/> <c:out value="${dossier.valeurs['prenom']}"/></h1>
    <c:choose>
      <c:when test="${dossier.soumis}"><span class="bd info">Dossier soumis · <c:out value="${dossier.numeroInscription}"/></span></c:when>
      <c:when test="${etat.complet}"><span class="bd ok">Prêt</span></c:when>
      <c:otherwise><span class="bd warn">En cours</span></c:otherwise>
    </c:choose>
  </div>
  <c:if test="${not dossier.soumis}">
  <div class="act">
    <div class="next">
      <c:choose>
        <c:when test="${not etat.infosCompletes}"><p class="etape">Certaines informations restent à renseigner</p><a class="btn p" href="${bInfos}">Compléter</a></c:when>
        <c:when test="${not etat.infosConfirmees}"><p class="etape">Vos informations sont à confirmer</p><a class="btn p" href="${bInfos}">Vérifier et confirmer</a></c:when>
        <c:when test="${not etat.piecesCompletes}"><p class="etape"><c:out value="${etat.piecesRequises - etat.piecesDeposees}"/> pièce(s) obligatoire(s) manquante(s)</p><a class="btn p" href="${bPieces}">Déposer les pièces</a></c:when>
        <c:otherwise><p class="etape">Tout est prêt, vous pouvez envoyer le dossier</p><a class="btn p" href="${bSuivi}">Soumettre</a></c:otherwise>
      </c:choose>
    </div>
  </div>
  </c:if>
</div>
<ol class="etapes" aria-label="Étapes de l’inscription">
  <li class="${etat.infosCompletes and etat.infosConfirmees ? 'terminee' : 'active'}"><span class="etape-num">01</span><span><b>Vos informations</b><small>${etat.infosCompletes ? (etat.infosConfirmees ? 'Validées' : 'À valider') : 'À renseigner'}</small></span></li>
  <li class="${paiementTermine or quittanceDeposee or dossier.soumis ? 'terminee' : 'active'}"><span class="etape-num">02</span><span><b>Droits d’inscription</b><small>${dossier.soumis ? 'Quittance transmise' : (paiementTermine ? 'Terminé' : (quittanceDeposee ? 'Quittance reçue' : 'En cours'))}</small></span></li>
  <li class="${etat.piecesCompletes or dossier.soumis ? 'terminee' : 'active'}"><span class="etape-num">03</span><span><b>Vos pièces</b><small>${dossier.soumis ? 'Jointes au dossier' : (etat.piecesCompletes ? 'Toutes reçues' : 'À fournir')}</small></span></li>
  <li class="${dossier.soumis ? 'terminee' : ''}"><span class="etape-num">04</span><span><b>Envoi du dossier</b><small>${dossier.soumis ? 'En attente d’examen' : (etat.complet ? 'Prêt à envoyer' : 'Après les autres étapes')}</small></span></li>
</ol>
