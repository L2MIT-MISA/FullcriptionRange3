<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="titrePage" value="Paramètres"/>
<c:set var="descriptionPage" value="Date et heure limites de la campagne de préinscription."/>
<%@ include file="fragments/entete.jsp" %>

    <c:if test="${param.ok == '1'}">
        <p class="succes" role="status">Date limite enregistrée.</p>
    </c:if>
    <c:if test="${not empty erreur}">
        <p class="erreur" role="alert"><c:out value="${erreur}"/></p>
    </c:if>

    <c:if test="${not empty annee}">
        <section class="carte carte-large">
            <h2>Année active : <c:out value="${annee.libelle}"/></h2>
            <dl class="detail-grid">
                <dt>Ouverture</dt><dd><c:out value="${annee.dateOuverture}"/></dd>
                <dt>Fermeture</dt><dd><c:out value="${annee.dateFermeture}"/></dd>
                <dt>Date limite de préinscription</dt>
                <dd>
                    <c:choose>
                        <c:when test="${not empty dateLimiteAffichage}">
                            <strong><c:out value="${dateLimiteAffichage}"/></strong>
                        </c:when>
                        <c:otherwise>Aucune limite</c:otherwise>
                    </c:choose>
                </dd>
            </dl>

            <form method="post" action="${pageContext.request.contextPath}/admin/parametres">
                <input type="hidden" name="csrf" value="${csrf}">
                <div class="champ">
                    <label for="dateLimite">Nouvelle date et heure limites</label>
                    <input type="datetime-local" id="dateLimite" name="dateLimite"
                           value="<c:out value='${dateLimiteValeur}'/>">
                </div>
                <p class="note">Laisser vide pour retirer la date limite.</p>
                <button type="submit" class="bouton">Enregistrer</button>
            </form>
        </section>
    </c:if>
<%@ include file="fragments/pied.jsp" %>
