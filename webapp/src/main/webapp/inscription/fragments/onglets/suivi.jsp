<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:url var="uInfos" value="/inscription/espace"><c:param name="filiere" value="${cle}"/><c:param name="section" value="informations"/></c:url>
<c:url var="uPieces" value="/inscription/espace"><c:param name="filiere" value="${cle}"/><c:param name="section" value="pieces"/></c:url>
<c:url var="uPaiement" value="/inscription/espace"><c:param name="filiere" value="${cle}"/><c:param name="section" value="paiement"/></c:url>
<c:set var="quittanceDeposee" value="false"/>
<c:forEach var="piece" items="${pieces}">
  <c:if test="${piece.code == 'QUITTANCE' and piece.depose}"><c:set var="quittanceDeposee" value="true"/></c:if>
</c:forEach>
<h2>Suivi de mon dossier</h2>
<p class="m">Filière : <c:out value="${dossier.mention}"/> · <c:out value="${dossier.parcours}"/></p>
<c:if test="${dossier.soumis}">
  <div class="note" role="status">Votre dossier a été envoyé à la scolarité. Numéro d’inscription : <b><c:out value="${dossier.numeroInscription}"/></b>. Il reste à être examiné.</div>
</c:if>
<div class="cartes">
  <div class="carte">
    <div class="carte-h">
      <div class="carte-t">Informations personnelles</div>
      <c:choose>
        <c:when test="${not etat.infosCompletes}"><span class="bd warn">À renseigner</span></c:when>
        <c:when test="${not etat.infosConfirmees}"><span class="bd neu">À valider</span></c:when>
        <c:otherwise><span class="bd ok">Validées</span></c:otherwise>
      </c:choose>
    </div>
    <p class="det">
      <c:choose>
        <c:when test="${not empty etat.champsManquants}">Il manque :
          <c:forEach var="m" items="${etat.champsManquants}" varStatus="st"><c:out value="${m}"/><c:if test="${not st.last}">, </c:if></c:forEach></c:when>
        <c:when test="${not etat.infosConfirmees}">Tout est renseigné. Reste à valider l’ensemble.</c:when>
        <c:otherwise>Renseignées et validées.</c:otherwise>
      </c:choose>
    </p>
    <c:if test="${not dossier.soumis}"><a class="btn s carte-a" href="${uInfos}">Ouvrir</a></c:if>
  </div>
  <div class="carte">
    <div class="carte-h">
      <div class="carte-t">Paiement des droits</div>
      <c:choose><c:when test="${dossier.soumis}"><span class="bd info">Transmise</span></c:when><c:when test="${quittanceDeposee}"><span class="bd info">Quittance reçue</span></c:when><c:otherwise><span class="bd warn">Quittance à fournir</span></c:otherwise></c:choose>
    </div>
    <p class="det"><c:choose><c:when test="${dossier.soumis}">La scolarité vérifiera la quittance avec le reste du dossier.</c:when><c:when test="${quittanceDeposee}">La scolarité vérifiera la quittance déposée.</c:when><c:otherwise>Consultez la Faculté pour connaître le montant et les modalités de paiement.</c:otherwise></c:choose></p>
    <a class="btn s carte-a" href="${uPaiement}">Voir</a>
  </div>
  <div class="carte">
    <div class="carte-h">
      <div class="carte-t">Pièces justificatives</div>
      <c:choose>
        <c:when test="${dossier.soumis}"><span class="bd info">Transmises</span></c:when>
        <c:when test="${etat.piecesCompletes}"><span class="bd ok">Au complet</span></c:when>
        <c:otherwise><span class="bd warn">En attente</span></c:otherwise>
      </c:choose>
    </div>
    <p class="det"><c:choose><c:when test="${dossier.soumis}">La scolarité examinera les pièces avec votre dossier.</c:when><c:otherwise><c:out value="${etat.piecesDeposees}"/> sur <c:out value="${etat.piecesRequises}"/> pièces obligatoires reçues
      <c:if test="${not empty etat.piecesManquantes}"><br>Il manque :
        <c:forEach var="m" items="${etat.piecesManquantes}" varStatus="st"><c:out value="${m}"/><c:if test="${not st.last}">, </c:if></c:forEach></c:if></c:otherwise></c:choose>
    </p>
    <c:if test="${not dossier.soumis}"><a class="btn s carte-a" href="${uPieces}">Ouvrir</a></c:if>
  </div>
</div>
<c:if test="${not dossier.soumis}">
<div class="sec">
  <h3>Soumission du dossier</h3>
  <c:choose>
    <c:when test="${etat.complet}">
      <p>Votre dossier est complet. Après la soumission, vous ne pourrez plus le modifier.</p>
      <form method="post" action="<c:url value='/inscription/espace/soumission'/>">
        <input type="hidden" name="csrf" value="<c:out value='${csrf}'/>">
        <input type="hidden" name="filiere" value="<c:out value='${cle}'/>">
        <div class="bar"><input type="checkbox" id="cert" name="certifie" required>
          <label for="cert" style="margin:0;font-weight:400">Je certifie que les informations et les pièces transmises sont exactes.</label></div>
        <button class="p" style="margin-top:1rem">Soumettre mon dossier</button>
      </form>
    </c:when>
    <c:otherwise>
      <p>Avant d’envoyer votre dossier, vérifiez les points suivants :</p>
      <ul class="chk">
        <li class="${etat.infosCompletes ? 'y' : ''}">Informations renseignées</li>
        <li class="${etat.infosConfirmees ? 'y' : ''}">Informations validées</li>
        <li class="${quittanceDeposee ? 'y' : ''}">Quittance reçue</li>
        <li class="${etat.piecesCompletes ? 'y' : ''}">Toutes les pièces obligatoires reçues</li>
      </ul>
      <button class="p" disabled aria-describedby="soumission-bloquee">Soumettre mon dossier</button>
      <p id="soumission-bloquee" class="m">Complétez les éléments signalés ci-dessus pour activer la soumission.</p>
    </c:otherwise>
  </c:choose>
</div>
</c:if>
