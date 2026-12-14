<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<h2>Droits d’inscription</h2>
<p class="m">Le paiement ne s’effectue pas sur ce site. Pour connaître le montant et les modalités, adressez-vous à la scolarité. Déposez ensuite la quittance dans l’onglet Pièces.</p>
<c:set var="quittanceDeposee" value="false"/>
<c:forEach var="piece" items="${pieces}">
  <c:if test="${piece.code == 'QUITTANCE' and piece.depose}"><c:set var="quittanceDeposee" value="true"/></c:if>
</c:forEach>
<div class="rows">
  <div class="row"><div><span class="m">Nature des frais</span><br><b>Droits d’inscription</b></div></div>
  <div class="row"><div><span class="m">Montant et modalités</span><br><b>Renseignements auprès de la Faculté des Sciences</b></div></div>
  <div class="row"><div><span class="m">Justificatif</span><br>
    <c:choose><c:when test="${dossier.soumis}"><span class="bd info">Transmis avec le dossier · contrôle en attente</span></c:when><c:when test="${quittanceDeposee}"><span class="bd info">Déposé · vérification administrative en attente</span></c:when><c:otherwise><span class="bd warn">Quittance à déposer</span></c:otherwise></c:choose>
  </div></div>
</div>
<c:if test="${not dossier.soumis}"><div class="sec"><a class="btn p" href="<c:url value='/inscription/espace'><c:param name='filiere' value='${cle}'/><c:param name='section' value='pieces'/></c:url>">Déposer ma quittance</a></div></c:if>
