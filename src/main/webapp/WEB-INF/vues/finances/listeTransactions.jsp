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
            <th>Montant (FCFA)</th>
            <th>Description</th>
            <th>Actions</th>
        </tr>
        <c:forEach var="tx" items="${transactions}">
            <tr>
                <!-- LocalDate affiché directement -->
                <td>${tx.dateTransaction}</td>

                <!-- Enum affiché directement (REVENU / DEPENSE) -->
                <td>${tx.type}</td>

                <!-- Montant en FCFA -->
                <td><fmt:formatNumber value="${tx.montant}" type="currency" currencyCode="XOF"/></td>

                <td>${tx.description}</td>
                <td>
                    <a href="${pageContext.request.contextPath}/finances?action=edit&id=${tx.id}">Modifier</a> |
                    <a href="${pageContext.request.contextPath}/finances?action=delete&id=${tx.id}"
                       onclick="return confirm('Supprimer cette transaction ?');">Supprimer</a>
                </td>
            </tr>
        </c:forEach>

        <!-- Totaux financiers -->
        <tr>
            <td colspan="2"><strong>Total Revenus :</strong></td>
            <td><fmt:formatNumber value="${totalRevenus}" type="currency" currencyCode="XOF"/></td>
            <td colspan="2"></td>
        </tr>
        <tr>
            <td colspan="2"><strong>Total Dépenses :</strong></td>
            <td><fmt:formatNumber value="${totalDepenses}" type="currency" currencyCode="XOF"/></td>
            <td colspan="2"></td>
        </tr>
        <tr>
            <td colspan="2"><strong>Revenu Net :</strong></td>
            <td><fmt:formatNumber value="${revenuNet}" type="currency" currencyCode="XOF"/></td>
            <td colspan="2"></td>
        </tr>
    </table>
</main>

</body>
</html>
