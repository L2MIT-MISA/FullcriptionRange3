<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Connexion</title>
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/loginAdmin.css">
</head>
<body class="auth">
<main class="card">
  <h1>Login</h1>
  <form action="login" method="post">
    <label> Identifiant  : <input name="username" required></label></br></br>
    <label> Mot de passe : <input name="password" type="password" required></label></br></br>
    <button>Se connecter</button>
  </form>
</main>
</body>
</html>
