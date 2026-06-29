<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <title>Inicio</title>
	<style>
			body {
			font-family: sans-serif;
			text-align: center;
			margin-top: 100px;
			}
			
			.welcome-card{
			border:1px solid #ccc;
			display:inline-block;
			padding: 30px;	
			border-radius: 10px;
			}
			
			a{
			display: inline-block;
			text-align: center;
			text-decoration: none ;
			font-weight: bold;
			font-size: 20px;
			padding: 10px 15px;
			background-color: black;
			color: white;
			border:none;
			cursor:pointer;
			width:max-content;
			margin:0 auto;
			font-size: 1em;
			box-sizing: border-box;
			border-radius: 10px;
			}
			
	
	</style>
</head>
<body>
	<div class="welcome-card">
	<h1>Bienvenid@ de vuelta a la aplicacion de Login y Registro</h1>
	<br>
	<a href="/logout">Cerrar Sesion</a>
	</div>
</body>
</html>