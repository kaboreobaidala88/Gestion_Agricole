<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Formulaire Intrant</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
</head>
<body>

<jsp:include page="/WEB-INF/vues/includes/header.jsp"/>

<main class="container">
    <h1>
        <c:choose>
            <c:when test="${empty intrantSaisi.id}">Ajouter un Intrant</c:when>
            <c:otherwise>Modifier l’Intrant</c:otherwise>
        </c:choose>
    </h1>

    <!-- Affichage des erreurs éventuelles -->
    <c:if test="${not empty erreur}">
        <div class="error">${erreur}</div>
    </c:if>

    <form action="${pageContext.request.contextPath}/intrants" method="post">
        <input type="hidden" name="id" value="${intrantSaisi.id}">

        <label for="nom">Nom :</label>
        <input type="text" id="nom" name="nom" value="${intrantSaisi.nom}" required><br>

        <label for="unite">Unité :</label>
        <input type="text" id="unite" name="unite" value="${intrantSaisi.unite}" required><br>

        <label for="quantite">Quantité :</label>
        <input type="number" step="0.01" id="quantite" name="quantite" value="${intrantSaisi.quantite}" required><br>

        <label for="seuilAlerte">Seuil d’alerte :</label>
        <input type="number" id="seuilAlerte" name="seuilAlerte" value="${intrantSaisi.seuilAlerte}" required><br>

        <input type="submit" value="Enregistrer">
    </form>
</main>

</body>
</html>
