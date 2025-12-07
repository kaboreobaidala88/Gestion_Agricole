<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<%@taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Formulaire Récolte</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
</head>
<body>

<jsp:include page="/WEB-INF/vues/includes/header.jsp"/>

<main class="container">
    <h1>
        <c:choose>
            <c:when test="${empty recolteSaisie.id}">Ajouter une Récolte</c:when>
            <c:otherwise>Modifier la Récolte</c:otherwise>
        </c:choose>
    </h1>

    <form action="${pageContext.request.contextPath}/recoltes" method="POST">
        <input type="hidden" name="id" value="${recolteSaisie.id}">
        
        Culture :
        <select name="cultureId" required>
            <option value="">-- Sélectionnez une culture --</option>
            <c:forEach var="culture" items="${culturesDisponibles}">
                <option value="${culture.id}" <c:if test="${recolteSaisie.culture.id eq culture.id}">selected</c:if>>
                    ${culture.nom} (${culture.variete})
                </option>
            </c:forEach>
        </select><br>
        
        Date Récolte : 
        <input type="date" name="dateRecolte" 
               value="<fmt:formatDate value='${recolteSaisie.dateRecolte}' pattern='yyyy-MM-dd'/>" required><br>
        
        Quantité : <input type="number" step="0.01" name="quantite" value="${recolteSaisie.quantite}" required><br>
        Unité : <input type="text" name="unite" value="${recolteSaisie.unite}" required><br>
        Valeur Estimée (€) : <input type="number" step="0.01" name="valeurVenteEstimee" value="${recolteSaisie.valeurVenteEstimee}"><br>
        
        <input type="submit" value="Enregistrer">
    </form>
</main>

</body>
</html>
