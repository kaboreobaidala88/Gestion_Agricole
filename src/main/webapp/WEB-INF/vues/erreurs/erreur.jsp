<%@ page isErrorPage="true" contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Erreur</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<jsp:include page="/WEB-INF/vues/includes/header.jsp"/>

<main class="container">
    <h1>Oups! Une erreur est survenue ⚠️</h1>
    <p><strong>Message :</strong> ${jakarta.servlet.error.message}</p>
    <p><strong>URI :</strong> ${jakarta.servlet.error.request_uri}</p>
    <a href="${pageContext.request.contextPath}/dashboard">Retour au Tableau de Bord</a>
</main>

</body>
</html>
