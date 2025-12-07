<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>AgriConnect - Tableau de Bord</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
</head>
<body>

<header class="header">
    <div class="container">
        <h1><i class="fa-solid fa-seedling"></i> Tableau de Bord</h1>
        <nav>
            <a href="${pageContext.request.contextPath}/index.jsp">Accueil</a>
        </nav>
    </div>
</header>

<main class="container">
    <h2>Résumé de l’exploitation agricole</h2>

    <div class="grid">
        <!-- Cultures -->
        <div class="card">
            <i class="fa-solid fa-leaf"></i>
            <h3>Cultures en cours</h3>
            <p>${nbCultures} cultures enregistrées</p>
        </div>

        <!-- Travaux -->
        <div class="card">
            <i class="fa-solid fa-tractor"></i>
            <h3>Travaux réalisés</h3>
            <p>${nbTravaux} travaux agricoles</p>
        </div>

        <!-- Récoltes -->
        <div class="card">
            <i class="fa-solid fa-wheat-awn"></i>
            <h3>Récoltes</h3>
            <p>${nbRecoltes} récoltes enregistrées</p>
        </div>

        <!-- Intrants -->
        <div class="card">
            <i class="fa-solid fa-boxes-stacked"></i>
            <h3>Intrants disponibles</h3>
            <p>Total en stock : ${totalQuantiteIntrants}</p>
            <c:if test="${not empty intrantsAlertes}">
                <p style="color:red;">⚠ Intrants en stock bas : ${intrantsAlertes.size()}</p>
            </c:if>
        </div>

        <!-- Finances -->
        <div class="card">
            <i class="fa-solid fa-coins"></i>
            <h3>Finances</h3>
            <p class="revenu">Revenus : ${totalRevenus}</p>
            <p class="depense">Dépenses : ${totalDepenses}</p>
            <p class="net"><strong>Revenu net : ${revenuNet}</strong></p>
        </div>
    </div>
</main>

</body>
</html>
