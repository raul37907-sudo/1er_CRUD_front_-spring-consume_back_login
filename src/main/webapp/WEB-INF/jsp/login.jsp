
<!--


<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>  
<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f4f4;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            margin: 0;
        }

        .login-box {
            background: #fff;
            padding: 25px 30px;
            border-radius: 8px;
            box-shadow: 0 4px 8px rgba(0,0,0,0.1);
            width: 320px;
            text-align: center;
        }

        .login-box h2 {
            margin-bottom: 20px;
            color: #333;
        }

        .login-box label {
            display: block;
            text-align: left;
            margin-top: 10px;
            color: #555;
            font-size: 14px;
        }

        .login-box input {
            width: 100%;
            padding: 10px;
            margin-top: 5px;
            border: 1px solid #ccc;
            border-radius: 4px;
        }

        .login-box button {
            width: 100%;
            padding: 10px;
            margin-top: 15px;
            background-color: #4CAF50;
            border: none;
            color: white;
            font-size: 16px;
            border-radius: 4px;
            cursor: pointer;
        }

        .login-box button:hover {
            background-color: #45a049;
        }

        .login-box a {
            display: block;
            margin-top: 15px;
            color: #007BFF;
            text-decoration: none;
        }

        .login-box a:hover {
            text-decoration: underline;
        }

        .error {
            color: red;
            margin-top: 10px;
        }

        .success {
            color: green;
            margin-top: 10px;
        }
    </style>
</head>
<body>
    <div class="login-box">
        <h2>Inicie sesión</h2>

        <form action="/auth/login" method="post">
  <input type="email" name="mail" placeholder="Ingesa tu Correo" required>
  <input type="password" name="password" placeholder="Ingresa tu Contraseña" required>
  <button type="submit">Login</button>
</form>

        <a href="/auth/register">¿No tienes cuenta? Regístrate aquí</a>                 

       Mostrar mensaje de error si existe                                   se bede de comentar
       
        <c:if test="${not empty error}">
            <p class="error">${error}</p>
        </c:if>

       Mostrar mensaje de éxito si existe                                   se deb de comentar
        <c:if test="${not empty success}">
         <p class="success">${success}</p>  
        </c:if>
    </div>
</body>
</html>                                                -->



