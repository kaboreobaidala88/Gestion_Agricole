<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>AgriConnect - Menu Principal</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
</head>
<body>

<jsp:include page="/WEB-INF/vues/includes/header.jsp"/>

<main class="container">
    <h2>Tableau de Bord de l'Exploitation 🌾</h2>
    <p>Accédez rapidement à tous les modules de gestion de votre activité agricole.</p>

    <div class="grid">
        <a href="${pageContext.request.contextPath}/dashboard" class="card">
            <i class="fa-solid fa-chart-line"></i>
            <div><h3>Résumé & Dashboard</h3></div>
        </a>
        <a href="${pageContext.request.contextPath}/cultures" class="card">
            <i class="fa-solid fa-leaf"></i>
            <div><h3>Gestion des Cultures</h3></div>
        </a>
        <a href="${pageContext.request.contextPath}/travaux" class="card">
            <i class="fa-solid fa-tractor"></i>
            <div><h3>Travaux Agricoles</h3></div>
        </a>
        <a href="${pageContext.request.contextPath}/intrants" class="card">
            <i class="fa-solid fa-boxes-stacked"></i>
            <div><h3>Gestion des Intrants</h3></div>
        </a>
        <a href="${pageContext.request.contextPath}/recoltes" class="card">
            <i class="fa-solid fa-wheat-awn"></i>
            <div><h3>Suivi des Récoltes</h3></div>
        </a>
        <a href="${pageContext.request.contextPath}/finances" class="card">
            <i class="fa-solid fa-euro-sign"></i>
            <div><h3>Journal Financier</h3></div>
        </a>
    </div>
</main>

</body>
</html>
