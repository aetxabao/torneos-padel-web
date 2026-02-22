<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta http-equiv="Cache-Control" content="no-store, must-revalidate">
    <meta http-equiv="Expires" content="0">
    <meta http-equiv="Pragma" content="no-cache">
    <link rel="icon" type="image/x-icon" href="/imgs/icons/favicon.ico">
    <link rel="stylesheet" type="text/css" href="/css/login.css">
    <title>Login</title>
</head>
<body>
<div class="login-container">
    <h1>Torneos de Paddle</h1>
    <form method="POST" action="autenticar">
        <div class="form-group">
            <input type="text" id="alias" name="alias" placeholder="Usuario" value="${username}" required>
        </div>
        <#if error>
            <p class="msg-error">Compruebe sus credenciales</p>
        </#if>
        <div class="form-group">
            <input type="password" id="password" name="password" placeholder="Password" required>
        </div>
        <button type="submit" class="btn">Login</button>
    </form>
</div>
</body>
</html>
