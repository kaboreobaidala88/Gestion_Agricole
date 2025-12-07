<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<%@taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Formulaire Culture</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
</head>
<body>

<jsp:include page="/WEB-INF/vues/includes/header.jsp"/>

<main class="container">
    <h1>
        <c:choose>
            <c:when test="${empty cultureSaisie.id}">Ajouter une Culture</c:when>
            <c:otherwise>Modifier la Culture</c:otherwise>
        </c:choose>
    </h1>

    <form action="${pageContext.request.contextPath}/cultures" method="POST">
        <input type="hidden" name="id" value="${cultureSaisie.id}">
        Nom : <input type="text" name="nom" value="${cultureSaisie.nom}" required><br>
        Variété : <input type="text" name="variete" value="${cultureSaisie.variete}" required><br>
        Date Semis : 
        <input type="date" name="dateSemis" 
               value="<fmt:formatDate value='${cultureSaisie.dateSemis}' pattern='yyyy-MM-dd'/>"><br>
        Date Récolte Prévue : 
        <input type="date" name="dateRecoltePrevue" 
               value="<fmt:formatDate value='${cultureSaisie.dateRecoltePrevue}' pattern='yyyy-MM-dd'/>"><br>
        Superficie : <input type="number" step="0.01" name="superficie" value="${cultureSaisie.superficie}" required><br>
        Statut :
        <select name="statut">
            <option value="Planifiée" <c:if test="${cultureSaisie.statut eq 'Planifiée'}">selected</c:if>>Planifiée</option>
            <option value="En croissance" <c:if test="${cultureSaisie.statut eq 'En croissance'}">selected</c:if>>En croissance</option>
            <option value="Récoltée" <c:if test="${cultureSaisie.statut eq 'Récoltée'}">selected</c:if>>Récoltée</option>
            <option value="Archivée" <c:if test="${cultureSaisie.statut eq 'Archivée'}">selected</c:if>>Archivée</option>
        </select><br>
        <input type="submit" value="Enregistrer">
    </form>
</main>

</body>
</html>
