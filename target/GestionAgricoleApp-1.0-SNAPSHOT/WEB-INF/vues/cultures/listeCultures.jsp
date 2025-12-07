<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Liste des Cultures</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
</head>
<body>

<jsp:include page="/WEB-INF/vues/includes/header.jsp"/>

<main class="container">
    <h1>Liste des Cultures 🌾</h1>
    <a href="${pageContext.request.contextPath}/cultures?action=new">➕ Ajouter une Culture</a>
    <table>
        <tr>
            <th>Nom</th>
            <th>Variété</th>
            <th>Date Semis</th>
            <th>Superficie</th>
            <th>Statut</th>
            <th>Actions</th>
        </tr>
        <c:forEach var="culture" items="${cultures}">
            <tr>
                <td>${culture.nom}</td>
                <td>${culture.variete}</td>
                <!-- Affichage direct du LocalDate -->
                <td>${culture.dateSemis}</td>
                <td>${culture.superficie}</td>
                <td>${culture.statut}</td>
                <td>
                    <a href="${pageContext.request.contextPath}/cultures?action=edit&id=${culture.id}">Modifier</a> |
                    <a href="${pageContext.request.contextPath}/cultures?action=delete&id=${culture.id}"
                       onclick="return confirm('Supprimer cette culture ?');">Supprimer</a>
                </td>
            </tr>
        </c:forEach>
    </table>
</main>

</body>
</html>
