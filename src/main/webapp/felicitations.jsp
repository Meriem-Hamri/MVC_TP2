<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Félicitations</title>
</head>
<body>
    <h1>Félicitations !</h1>

    <p>Vous avez trouvé le nombre mystérieux : ${jeu.nombreMystere}</p>
    <p>Nombre de tentatives effectuées : ${jeu.tentatives}</p>

    <a href="${pageContext.request.contextPath}/jeu">Nouvelle partie</a>
</body>
</html>
