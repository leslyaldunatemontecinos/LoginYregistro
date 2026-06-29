package com.javaSpring.examen.modelos;

import jakarta.validation.constraints.NotBlank;

public class LoginUsuario {
	
	
	@NotBlank(message="El nombre de usuario es requerido para ingresar.")
    private String loginNombreUsuario;
	
	@NotBlank(message="La contraseña es requerida.")
    private String loginContrasena;
	
	public LoginUsuario() {
	}
	
	//Getters y setters
	public String getLoginNombreUsuario() {
		return loginNombreUsuario;
	}
	public void setLoginNombreUsuario(String loginNombreUsuario) {
		this.loginNombreUsuario = loginNombreUsuario;
	}
	public String getLoginContrasena() {
		return loginContrasena;
	}
	public void setLoginContrasena(String loginContrasena) {
		this.loginContrasena = loginContrasena;
	}
	
}
