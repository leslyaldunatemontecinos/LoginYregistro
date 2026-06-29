package com.javaSpring.examen.controladores;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.javaSpring.examen.modelos.LoginUsuario;
import com.javaSpring.examen.modelos.Usuario;
import com.javaSpring.examen.servicios.ServicioUsuario;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class ControladorUsuarios {
	
	@Autowired
	private ServicioUsuario servUsuarios;
	
	// mostrar formulario doble
	@GetMapping("/")
	public String index (Model model) {
		model.addAttribute("nuevoUsuario", new Usuario());
		model.addAttribute("loginUsuario", new LoginUsuario());
		return "index";
	}
	
	// Procesar registro
	@PostMapping("/procesa/registro")
	public String procesarRegistro(@Valid @ModelAttribute("nuevoUsuario")
	Usuario nuevoUsuario, BindingResult result, Model model, HttpSession session) {
		
		Usuario usuarioRegistrado =  servUsuarios.registrar(nuevoUsuario, result);
		if (result.hasErrors()) {
			model.addAttribute("loginUsuario", new LoginUsuario()); 
			
			return "index";		
		}
		
		// Guardar en sesion e ir a inicio
		session.setAttribute("usuarioId", usuarioRegistrado.getId()); 
		return "redirect:/inicio";
		}
	
	//Procesar login
	@PostMapping ("/procesa/login")
	public String procesarLogin(@Valid @ModelAttribute("loginUsuario")
	LoginUsuario loginUsuario, BindingResult result, Model model, HttpSession session) {
		
	Usuario usuarioLogueado = servUsuarios.login(loginUsuario,result);
	
	if(result.hasErrors()) {
		model.addAttribute("nuevoUsuario", new Usuario());      
	
		model.addAttribute("loginUsuario", loginUsuario);
		return "index";
	}
	// Guardar en sesion e ir a inicio
	session.setAttribute("usuarioId", usuarioLogueado.getId());
		return "redirect:/inicio";
	}
	
	//Inicio (protegido por sesion)
	@GetMapping("/inicio")
	public String inicio(HttpSession session) {
		if(session.getAttribute("usuarioId") == null) {
			return "redirect:/";
			}
			return "inicio";
			}
	
	// Cerrar sesion
	@GetMapping("/logout")
	public String logout(HttpSession session) {
		session.invalidate();
		return "redirect:/";
	}
	}
