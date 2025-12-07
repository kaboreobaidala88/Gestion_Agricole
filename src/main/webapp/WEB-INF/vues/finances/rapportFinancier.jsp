<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<%@taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Rapport de Performance Financière</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
</head>
<body>

<jsp:include page="/WEB-INF/vues/includes/header.jsp"/>

<main class="container">
    <h1>Rapport de Performance Financière 📈</h1>
    
    <div class="result-box">
        <h2>Revenu Net Global</h2>
        <p class="net">
            <fmt:formatNumber value="${revenuNet}" type="currency" currencyCode="EUR" />
        </p>
        <p>Le revenu net représente la différence entre le total des revenus et le total des dépenses enregistrées.</p>
    </div>
    
    <h2>Détail des Flux</h2>
    <table>
        <tr>
            <td>Total des Revenus :</td>
            <td class="revenu">
                <fmt:formatNumber value="${totalRevenu}" type="currency" currencyCode="EUR" />
            </td>
        </tr>
        <tr>
            <td>Total des Dépenses :</td>
            <td class="depense">
                <fmt:formatNumber value="${totalDepense}" type="currency" currencyCode="EUR" />
            </td>
        </tr>
    </table>
    
    <hr>
    <p>Ce rapport couvre l'ensemble des transactions enregistrées dans le système.</p>
    <p><a href="${pageContext.request.contextPath}/finances">Voir l'historique complet des transactions</a></p>
    <p><a href="${pageContext.request.contextPath}/dashboard">Retour au Tableau de Bord</a></p>
</main>

</body>
</html>
