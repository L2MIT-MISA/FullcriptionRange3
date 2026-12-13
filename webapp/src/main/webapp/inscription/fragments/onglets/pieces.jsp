<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<h2>Pièces justificatives</h2>
<p class="m">PDF, JPG ou PNG, 5 Mo maximum par pièce. Une pièce déposée reste dans votre espace : vous pouvez en ajouter d’autres plus tard. Elle n’est valide qu’après contrôle par la scolarité.</p>
<c:if test="${dossier.soumis}"><div class="note">Dossier soumis : les pièces ont été transmises avec votre inscription.</div></c:if>
<c:if test="${not dossier.soumis}">
<form class="choix-cin" method="post" action="<c:url value='/inscription/espace/pieces'/>">
  <input type="hidden" name="csrf" value="<c:out value='${csrf}'/>">
  <input type="hidden" name="filiere" value="<c:out value='${cle}'/>">
  <input type="hidden" name="action" value="sansCin">
  <div class="bar"><input type="checkbox" id="sansCin" name="sansCin" value="on" ${dossier.sansCin ? 'checked' : ''}>
    <label for="sansCin">Je n’ai pas encore de CIN</label></div>
  <button class="s">Enregistrer mon choix</button>
</form>
</c:if>
<div class="pieces">
<c:forEach var="p" items="${pieces}">
  <div class="piece">
    <div class="piece-h">
      <div class="piece-t"><b><c:out value="${p.libelle}"/></b> <span class="m">· <c:out value="${p.requis ? 'obligatoire' : 'facultatif'}"/></span></div>
      <c:choose>
        <c:when test="${p.depose}"><span class="bd ok">Reçue</span></c:when>
        <c:when test="${dossier.soumis}"><span class="bd neu">Transmise</span></c:when>
        <c:otherwise><span class="bd ${p.requis ? 'warn' : 'neu'}">À fournir</span></c:otherwise>
      </c:choose>
    </div>
    <c:choose>
      <c:when test="${dossier.soumis}">
        <c:if test="${p.depose}">
          <div class="depot-zone depot-zone--lecture">
            <span class="piece-fichier"><b><c:out value="${p.nomFichier}"/></b>
              <span class="m"><c:out value="${p.tailleKo}"/> Ko · <c:out value="${p.dateDepot}"/></span></span>
          </div>
        </c:if>
      </c:when>
      <c:otherwise>
        <form class="depot ${p.depose ? 'existant' : 'neuf'}" method="post" action="<c:url value='/inscription/espace/pieces'/>" enctype="multipart/form-data">
          <input type="hidden" name="csrf" value="<c:out value='${csrf}'/>">
          <input type="hidden" name="filiere" value="<c:out value='${cle}'/>">
          <input type="hidden" name="action" value="upload">
          <input type="hidden" name="code" value="<c:out value='${p.code}'/>">
          <label class="depot-zone" for="f-${p.code}">
            <input type="file" id="f-${p.code}" name="fichier" accept=".pdf,.jpg,.jpeg,.png,application/pdf,image/jpeg,image/png" required>
            <c:choose>
              <c:when test="${p.depose}">
                <span class="piece-fichier"><b><c:out value="${p.nomFichier}"/></b>
                  <span class="m"><c:out value="${p.tailleKo}"/> Ko · <c:out value="${p.dateDepot}"/></span></span>
                <span class="depot-btn">Remplacer</span>
              </c:when>
              <c:otherwise>
                <span class="depot-zone__titre">Glissez le fichier ici ou cliquez pour le choisir</span>
                <span class="depot-btn">Choisir un fichier</span>
                <span class="depot-h">PDF, JPG ou PNG · 5 Mo maximum</span>
              </c:otherwise>
            </c:choose>
          </label>
          <div class="depot-actions">
            <c:if test="${p.depose}">
              <c:url var="telecharger" value="/inscription/espace/piece">
                <c:param name="filiere" value="${cle}"/><c:param name="code" value="${p.code}"/>
              </c:url>
              <a class="btn s depot-voir" href="${telecharger}" target="_blank" rel="noopener">Voir</a>
            </c:if>
            <button class="s depot-envoyer">Envoyer</button>
          </div>
        </form>
      </c:otherwise>
    </c:choose>
  </div>
</c:forEach>
</div>
