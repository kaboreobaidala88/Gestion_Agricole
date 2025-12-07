<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<%@taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Formulaire Travail Agricole</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
</head>
<body>

<jsp:include page="/WEB-INF/vues/includes/header.jsp"/>

<main class="container">
    <h1>
        <c:choose>
            <c:when test="${empty travailSaisi.id}">Ajouter un Travail Agricole</c:when>
            <c:otherwise>Modifier le Travail Agricole</c:otherwise>
        </c:choose>
    </h1>

    <form action="${pageContext.request.contextPath}/travaux" method="POST">
        <input type="hidden" name="id" value="${travailSaisi.id}">
        
        Culture :
        <select name="cultureId" required>
            <option value="">-- Sélectionnez une culture --</option>
            <c:forEach var="culture" items="${cultures}">
                <option value="${culture.id}" <c:if test="${travailSaisi.culture.id eq culture.id}">selected</c:if>>
                    ${culture.nom} (${culture.variete})
                </option>
            </c:forEach>
        </select><br>
        
        Date : 
        <input type="date" name="dateTravail" 
               value="<fmt:formatDate value='${travailSaisi.dateTravail}' pattern='yyyy-MM-dd'/>"><br>
        
        Description : <input type="text" name="description" value="${travailSaisi.description}" required><br>
        Coût (€) : <input type="number" step="0.01" name="cout" value="${travailSaisi.cout}" required><br>
        
        <input type="submit" value="Enregistrer">
    </form>
</main>

</body>
</html>
