<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<%@taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Liste des Travaux Agricoles</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
</head>
<body>

<jsp:include page="/WEB-INF/vues/includes/header.jsp"/>

<main class="container">
    <h1>Historique des Travaux 🚜</h1>
    <a href="${pageContext.request.contextPath}/travaux?action=new">➕ Ajouter un Travail Agricole</a>
    <table>
        <tr>
            <th>ID</th>
            <th>Culture</th>
            <th>Date</th>
            <th>Description</th>
            <th>Coût (€)</th>
            <th>Actions</th>
        </tr>
        <c:forEach var="travail" items="${travaux}">
            <tr>
                <td>${travail.id}</td>
                <td>${travail.culture.nom} (${travail.culture.variete})</td>
                <td><fmt:formatDate value="${travail.dateTravail}" pattern="yyyy-MM-dd"/></td>
                <td>${travail.description}</td>
                <td><fmt:formatNumber value="${travail.cout}" type="currency" currencyCode="EUR"/></td>
                <td>
                    <a href="${pageContext.request.contextPath}/travaux?action=edit&id=${travail.id}">Modifier</a> |
                    <a href="${pageContext.request.contextPath}/travaux?action=delete&id=${travail.id}"
                       onclick="return confirm('Supprimer ce travail ?');">Supprimer</a>
                </td>
            </tr>
        </c:forEach>
    </table>
</main>

</body>
</html>
