package com.javaSpring.examen.servicios;

import java.util.Optional;

import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;

import com.javaSpring.examen.modelos.LoginUsuario;
import com.javaSpring.examen.modelos.Usuario;
import com.javaSpring.examen.repositorios.UsuarioRepositorio;

@Service
public class ServicioUsuario {

		
		@Autowired
		private UsuarioRepositorio repo;
		
		// LOGICA PARA EL REGISTRO
		public Usuario registrar(Usuario nuevoUsuario, BindingResult result) {
			
			//1.Validar si el Nombre de usuario ya existe en la BD
			if (repo.findByNombreUsuario(nuevoUsuario.getNombreUsuario()).isPresent()) {
				result.rejectValue("nombreUsuario", "Unico", "Ese nombre de usuario ya esta en uso.");
			}
			
			//2. Validar si el correo ya existe en la BD
			if (repo.findByCorreo(nuevoUsuario.getCorreo()).isPresent()) {
				result.rejectValue("correo", "Unico", "Este correo electronico ya esta registrado.");
			}
			
			//3. Validar que la contrasena coincida con la confirmacion
			if (!nuevoUsuario.getContrasena().equals(nuevoUsuario.getConfirmacionContrasena())) {
				result.rejectValue("confirmacionContrasena", "contrasenaIncorrecta", "Las contraseñas no coinciden.");
			}
			
			// Si fallo cualquiera de las 3 de arriba, detenemos el proceso
			if(result.hasErrors()) {
				return null;
			}
			
			//4. Si todo esta perfecto, encriptamos con BCcrypt antes de guardar
			String contrasenaEncriptada = BCrypt.hashpw(nuevoUsuario.getContrasena(),BCrypt.gensalt());
			nuevoUsuario.setContrasena(contrasenaEncriptada);
			
			// Guardamos el usuario de la BD con la contrasena segura
			return repo.save(nuevoUsuario);	
		}
			
			
			// Logica para el LOGIN
			public Usuario login(LoginUsuario nuevoLogin, BindingResult result) {
				
				//1. Buscar si el usuario existe por su username
				Optional<Usuario> usuarioBuscado = repo.findByNombreUsuario(nuevoLogin.getLoginNombreUsuario());
				
				// sino existe, lanzamos error generico
				if(!usuarioBuscado.isPresent()) {
					result.rejectValue("loginContrasena", "Password", "Credenciales invalidas");
					return null;
				}
				
				Usuario usuario = usuarioBuscado.get();
				
				//2. Si el usuario existe, comparamos la contrasena en texto plano con el hash de la BD
				if(!BCrypt.checkpw(nuevoLogin.getLoginContrasena(), usuario.getContrasena())) {
					result.rejectValue("loginContrasena", "contrasena", "Credenciales invalidas");
				}
				
				// Si hay errores en las credenciales
				if(result.hasErrors()) {
					return null;
				}
				
				// si todo coincide, devolvemos el usuario para iniciar sesion
				return usuario;
				}
			}
			