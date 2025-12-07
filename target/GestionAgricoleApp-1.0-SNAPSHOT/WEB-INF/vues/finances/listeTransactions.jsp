<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<%@taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Transactions Financières</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
</head>
<body>

<jsp:include page="/WEB-INF/vues/includes/header.jsp"/>

<main class="container">
    <h1>Transactions Financières 💰</h1>
    <a href="${pageContext.request.contextPath}/finances?action=new">➕ Ajouter une Transaction</a>
    <table>
        <tr>
            <th>Date</th>
            <th>Type</th>
            <th>Montant (€)</th>
            <th>Description</th>
            <th>Actions</th>
        </tr>
        <c:forEach var="tx" items="${transactions}">
            <tr>
                <td><fmt:formatDate value="${tx.dateTransaction}" pattern="yyyy-MM-dd"/></td>
                <td>${tx.type}</td>
                <td><fmt:formatNumber value="${tx.montant}" type="currency" currencyCode="EUR"/></td>
                <td>${tx.description}</td>
                <td>
                    <a href="${pageContext.request.contextPath}/finances?action=edit&id=${tx.id}">Modifier</a> |
                    <a href="${pageContext.request.contextPath}/finances?action=delete&id=${tx.id}"
                       onclick="return confirm('Supprimer cette transaction ?');">Supprimer</a>
                </td>
            </tr>
        </c:forEach>
    </table>
</main>

</body>
</html>
