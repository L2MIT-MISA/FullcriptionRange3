<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<h2>Droits d’inscription</h2>
<p class="m">Enregistrez chaque versement bancaire effectué : numéro de référence et montant. 
              Vous pouvez ajouter plusieurs versements si vous payez en plusieurs fois.
</p>

<div class="rows">
  <div class="row">
    <div>
      <span class="m">Statut du paiement</span><br>
      <c:choose>
        <c:when test="${paiementTermine}"><span class="bd ok">Terminé</span></c:when>
        <c:otherwise><span class="bd warn">En cours</span></c:otherwise>
      </c:choose>
    </div>
    <div><span class="m">Total versé</span><br><b><c:out value="${totalVerse}"/> Ar</b></div>
    <div><span class="m">Montant des droits</span><br><b><c:out value="${montantDroits}"/> Ar</b></div>
    <div><span class="m">Reste à verser</span><br><b><c:out value="${reste}"/> Ar</b></div>
  </div>
</div>

<h3 style="margin-top:1.6rem">Mes versements</h3>

<c:choose>
  <c:when test="${empty versements}">
    <p class="m">Aucun versement enregistré pour le moment.</p>
  </c:when>
  <c:otherwise>
    <div class="rows">
      <c:forEach var="v" items="${versements}">
        <div class="row">
          <div>
            <span class="m">Référence bancaire</span><br>
            <b><c:out value="${v.reference}"/></b>
          </div>
          <div>
            <span class="m">Montant versé</span><br>
            <b><c:out value="${v.montant}"/> Ar</b>
          </div>
          <div>
            <c:if test="${not dossier.soumis}">
              <form method="post" action="<c:url value='/inscription/espace/paiement'/>">
                <input type="hidden" name="csrf" value="<c:out value='${csrf}'/>">
                <input type="hidden" name="filiere" value="<c:out value='${cle}'/>">
                <input type="hidden" name="action" value="supprimer">
                <input type="hidden" name="id" value="${v.id}">
                <button class="s">Supprimer</button>
              </form>
            </c:if>
          </div>
        </div>
      </c:forEach>
    </div>
  </c:otherwise>
</c:choose>

<c:choose>
  <c:when test="${dossier.soumis}">
    <div class="note">Dossier soumis : les versements ne sont plus modifiables.</div>
  </c:when>
  <c:when test="${paiementTermine}">
    <div class="note ok">Le montant des droits d’inscription est entièrement versé.</div>
  </c:when>
  <c:otherwise>
    <div class="sec">
      <h3>Ajouter un versement</h3>
      <form method="post" action="<c:url value='/inscription/espace/paiement'/>">
        <input type="hidden" name="csrf" value="<c:out value='${csrf}'/>">
        <input type="hidden" name="filiere" value="<c:out value='${cle}'/>">
        <input type="hidden" name="action" value="ajouter">

        <label for="reference">Numéro de référence bancaire</label>
        <input type="text" id="reference" name="reference" maxlength="80" placeholder="BNI-2026-004521" required>

        <label for="montant">Montant versé (Ar)</label>
        <input type="number" id="montant" name="montant" min="1" step="0.01" required>

        <button class="p" style="margin-top:1rem">Ajouter le versement</button>
      </form>
    </div>
  </c:otherwise>
</c:choose>