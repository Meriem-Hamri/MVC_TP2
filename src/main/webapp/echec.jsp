<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Perdu</title>
</head>
<body>
    <h1>Perdu !</h1>

    <p>Vous avez utilisé vos ${jeu.tentatives} tentatives.</p>
    <p>Le nombre mystérieux était : ${jeu.nombreMystere}</p>

    <a href="${pageContext.request.contextPath}/jeu">Nouvelle partie</a>
</body>
</html>
