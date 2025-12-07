<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Formulaire Transaction Financière</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
</head>
<body>

<jsp:include page="/WEB-INF/vues/includes/header.jsp"/>

<main class="container">
    <h1>
        <c:choose>
            <c:when test="${empty transactionSaisie.id}">Ajouter une Transaction</c:when>
            <c:otherwise>Modifier la Transaction</c:otherwise>
        </c:choose>
    </h1>

    <!-- Affichage des erreurs éventuelles -->
    <c:if test="${not empty erreur}">
        <div class="error">${erreur}</div>
    </c:if>

    <form action="${pageContext.request.contextPath}/finances" method="post">
        <input type="hidden" name="id" value="${transactionSaisie.id}">

        <label for="dateTransaction">Date :</label>
        <input type="date" id="dateTransaction" name="dateTransaction"
               value="${transactionSaisie.dateTransaction}" required><br>

        <label for="description">Description :</label>
        <input type="text" id="description" name="description"
               value="${transactionSaisie.description}" required><br>

        <label for="montant">Montant (€) :</label>
        <input type="number" step="0.01" id="montant" name="montant"
               value="${transactionSaisie.montant}" required><br>

        <label for="type">Type :</label>
        <select id="type" name="type" required>
            <option value="Recette" <c:if test="${transactionSaisie.type eq 'Recette'}">selected</c:if>>Recette</option>
            <option value="Dépense" <c:if test="${transactionSaisie.type eq 'Dépense'}">selected</c:if>>Dépense</option>
        </select><br>

        <input type="submit" value="Enregistrer">
    </form>
</main>

</body>
</html>
