<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Liste des Intrants</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
</head>
<body>

<jsp:include page="/WEB-INF/vues/includes/header.jsp"/>

<main class="container">
    <h1>Gestion des Intrants 📦</h1>
    <a href="${pageContext.request.contextPath}/intrants?action=new">➕ Ajouter un Intrant</a>
    <table>
        <tr>
            <th>Nom</th>
            <th>Quantité</th>
            <th>Unité</th>
            <th>Seuil</th>
            <th>Actions</th>
        </tr>
        <c:forEach var="intrant" items="${intrants}">
            <tr>
                <td>${intrant.nom}</td>
                <td>${intrant.quantite}</td>
                <td>${intrant.unite}</td>
                <td>${intrant.seuilAlerte}</td>
                <td>
                    <a href="${pageContext.request.contextPath}/intrants?action=edit&id=${intrant.id}">Modifier</a> |
                    <a href="${pageContext.request.contextPath}/intrants?action=delete&id=${intrant.id}"
                       onclick="return confirm('Supprimer cet intrant ?');">Supprimer</a>
                </td>
            </tr>
        </c:forEach>
    </table>
</main>

</body>
</html>
