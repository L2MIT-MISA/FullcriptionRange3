/*affichage que les données des formulaires */
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.Map, jakarta.servlet.http.Part" %>
<%!
    /** Échappe le HTML (les données viennent de l'utilisateur). */
    static String h(String s) {
        return s == null ? "" : s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Confirmation</title>
</head>
<body>
<h1>Données reçues</h1>

<table border="1" cellpadding="6">
    <%-- Tous les paramètres texte envoyés par le formulaire --%>
    <% for (Map.Entry<String, String[]> e : request.getParameterMap().entrySet()) { %>
    <tr><th><%= h(e.getKey()) %></th><td><%= h(String.join(", ", e.getValue())) %></td></tr>
    <% } %>

    <%-- Les fichiers de l'étape 4 --%>
    <% for (String nom : new String[]{"piece_CIN", "piece_ACTE_NAISSANCE", "piece_RELEVE_NOTES"}) {
           Part p = request.getPart(nom); %>
    <tr>
        <th><%= nom %></th>
        <td><%= (p == null || p.getSize() == 0) ? "(aucun fichier)" : h(p.getSubmittedFileName()) + " - " + p.getSize() + " octets" %></td>
    </tr>
    <% } %>
</table>

<p><a href="<%= request.getContextPath() %>/preinscription">Nouvelle préinscription</a></p>
</body>
</html>