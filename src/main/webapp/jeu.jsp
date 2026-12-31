<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Jeu du nombre mystérieux</title>
</head>
<body>
    <h1>Jeu du nombre mystérieux</h1>

    <p>${jeu.message}</p>

    <form action="${pageContext.request.contextPath}/jeu" method="post">
        <p>
            Renseignez un nombre :
            <input type="number" name="nombre" min="1" max="100" required autofocus>
        </p>
        <p>Nombre de tentatives effectuées : ${jeu.tentatives}</p>
        <input type="submit" value="Envoyer">
    </form>
</body>
</html>
