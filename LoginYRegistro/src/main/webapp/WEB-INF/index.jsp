<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ page isErrorPage="true" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Acceso y Registro</title>
	<style>
		
		.container { display: flex;
		justify-content:space-around;
		padding: 20px;
		border-radius: 5px;
		}
		
		.box{ width: 45%;
		border:1px solid #ccc;
		padding: 20px;
		border-radius: 5px;
	 	}
		
	 	.form-group {
		margin-bottom: 15px;
		}
		
		.error {
		color:red;
		font-size: 0.9em;
		margin-left:10px;
		}
		
		input{
		width:100%;
		padding:8px;
		margin-top: 5 px;
		box-sizing: border-box;
		border-radius: 5px;
		}
		
		button {
		display: block;
		padding: 10px 15px;
		background-color: black;
		color: white;
		border:none;
		cursor:pointer;
		width:max-content;
		font-size: 1em;
		margin top: 15px;
		box-sizing: border-box;
		border-radius: 5px;
		}
			
		.btn-logint{
		background-color: rgb(0, 0, 0);
		}
	
	</style>
	</head>
	<body>
		
		<div class="container">
		<div class="box">
		<h2>Registrate</h2>
		<hr>
		<form:form action="/procesa/registro" method="POST" modelAttribute="nuevoUsuario">
		<div class ="form-group">
			<form:label path="nombreUsuario">Nombre de Usuario:</form:label>
			<form:input path="nombreUsuario" />
			<form:errors path="nombreUsuario" cssClass="error" />	
		</div>

		<div class="form-group">
			<form:label path="correo">Correo Electrónico:</form:label>
			<form:input path="correo" />
			<form:errors path="correo" cssClass="error" />			
		</div>
		<div class="form-group">
			<form:label path="nombre">Nombre Real:</form:label>
			<form:input path="nombre" />
			<form:errors path="nombre" cssClass="error" />			
		</div>
		<div class="form-group" class="form-group">
			<form:label path="apellido">Apellido:</form:label>
			<form:input path="apellido" />
			<form:errors path="apellido" cssClass="error" />			
		</div>
		<div class="form-group">	
			<form:label path="fechaDeNacimiento">Fecha de Nacimiento:</form:label>
			<form:input type="date" path="fechaDeNacimiento" />
			<form:errors path="fechaDeNacimiento" cssClass="error" />			
		</div>
		<div class="form-group">	
			<form:label path="contrasena">Contraseña:</form:label>
			<form:input type="password" path="contrasena" />	
			<form:errors path="contrasena" cssClass="error" />			
		</div>
		<div class="form-group">
			<form:label path="confirmacionContrasena">Confirmar Contraseña:</form:label>
			<form:input type="password" path="confirmacionContrasena" />
			<form:errors path="confirmacionContrasena" cssClass="error" />			
		</div>
		
		<button type="submit">Crear Cuenta</button>		
	</form:form>
</div>
		
	<div class="box">
		<h2>Iniciar Sesion</h2>
		<hr>
		<form:form action="/procesa/login" method="POST" modelAttribute="loginUsuario">
		<div class="form-group">
			<form:label path="loginNombreUsuario">Nombre de Usuario:</form:label>
			<form:input path="loginNombreUsuario"  />
			<form:errors path="loginNombreUsuario" cssClass="error" />			
		</div>
		
		<div class="form-group">
			<form:label path="loginContrasena">Contraseña:</form:label>
			<form:input type="password" path="loginContrasena" />
			<form:errors path="loginContrasena" cssClass="error" />			
		</div>
		
		<button type="submit" class="btn-login">Ingresar</button>		
		</form:form>
		</div>