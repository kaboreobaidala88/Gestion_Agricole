<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<%@taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Liste des Récoltes</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
</head>
<body>

<jsp:include page="/WEB-INF/vues/includes/header.jsp"/>

<main class="container">
    <h1>Historique des Récoltes 🥕</h1>
    <a href="${pageContext.request.contextPath}/recoltes?action=new">➕ Ajouter une Récolte</a>
    <table>
        <tr>
            <th>Culture</th>
            <th>Date</th>
            <th>Quantité</th>
            <th>Unité</th>
            <th>Valeur (€)</th>
            <th>Actions</th>
        </tr>
        <c:forEach var="recolte" items="${recoltes}">
            <tr>
                <td>${recolte.culture.nom} (${recolte.culture.variete})</td>
                 <td>${recolte.dateRecolte}</td>
                <td>${recolte.quantite}</td>
                <td>${recolte.unite}</td>
                <td>${recolte.valeurVenteEstimee}</td>
                <td>
                    <a href="${pageContext.request.contextPath}/recoltes?action=edit&id=${recolte.id}">Modifier</a> |
                    <a href="${pageContext.request.contextPath}/recoltes?action=delete&id=${recolte.id}"
                       onclick="return confirm('Supprimer cette récolte ?');">Supprimer</a>
                </td>
            </tr>
        </c:forEach>
    </table>
</main>

</body>
</html>
