<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Faso Koobo</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
</head>
<body>
<header class="header">
    <div class="container">
        <!-- Logo / Titre -->
        <h1><i class="fa-solid fa-seedling"></i>FasoKoobo</h1>

        <!-- Barre de navigation -->
        <nav class="navbar">
            <ul>
                <li><a href="${pageContext.request.contextPath}/dashboard"><i class="fa-solid fa-chart-line"></i> Dashboard</a></li>
                <li><a href="${pageContext.request.contextPath}/cultures"><i class="fa-solid fa-leaf"></i> Cultures</a></li>
                <li><a href="${pageContext.request.contextPath}/travaux"><i class="fa-solid fa-tractor"></i> Travaux</a></li>
                <li><a href="${pageContext.request.contextPath}/intrants"><i class="fa-solid fa-boxes-stacked"></i> Intrants</a></li>
                <li><a href="${pageContext.request.contextPath}/recoltes"><i class="fa-solid fa-wheat-awn"></i> Récoltes</a></li>
                <li><a href="${pageContext.request.contextPath}/finances"><i class="fa-solid fa-coins"></i> Finances</a></li>
            </ul>
        </nav>
    </div>
</header>
</body>
</html>
