package com.javaSpring.examen.modelos;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name="usuarios")
public class Usuario{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message="El nombre de usuario es obligatorio.")
	@Size(min=3, max=15, message="El usuario debe tener entre 3 y 15 caracteres.")
	@Column(unique = true)
	private String nombreUsuario;
	
	@NotBlank(message="El correo es obligatorio.")
	@Email(message="Ingresa un correo electrónico válido.")
	@Column(unique = true)
	private String correo;
	
	@NotBlank(message="El nombre  es obligatorio.")
	@Size(min=3, message="El nombre debe tener al menos 3 caracteres.")
	@Pattern(regexp = "^[^0-9]*$", message="El nombre no puede contener numeros.")
	private String nombre;
	
	
	@NotBlank(message="El apellido  es obligatorio.")
	@Size(min=3, message="El apellido debe tener al menos 3 caracteres.")
	@Pattern(regexp = "^[^0-9]*$", message="El apellido no puede contener numeros.")
	private String apellido;
	
	@NotBlank(message="La contraseña es obligatoria.")
	@Size(min=8, message="La contraseña debe tener al menos 8 caracteres.")
	@Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).+$", message="La contraseña debe incluir al menos una mayúscula, una minúscula  y un número.")
	private String contrasena;
	
	@Transient
	private String confirmacionContrasena;
	
	@NotNull(message="La fecha de nacimiento es obligatorio.")
	@Past(message="La fecha de nacimiento debe ser pasada.")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private Date fechaDeNacimiento;
	
	@Column(updatable=false)
	private Date fechaCreacion;
	private Date fechaActualizacion;
	
	public Usuario() {}
	
	//Metodos automaticos para rellenar las fechas de creacion y actualizacion
	@PrePersist
	protected void onCreate() { 
		this.fechaCreacion = new Date(); 
		this.fechaActualizacion = new Date();}
	
	@PreUpdate
	protected void onUpdate() { 
		this.fechaActualizacion = new Date();}
	
	//GETTERS Y SETTERS 
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getNombreUsuario() {
		return nombreUsuario;
	}
	public void setNombreUsuario(String nombreUsuario) {
		this.nombreUsuario = nombreUsuario;
	}
	public String getCorreo() {
		return correo;
	}
	public void setCorreo(String correo) {
		this.correo = correo;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getApellido() {
		return apellido;
	}
	public void setApellido(String apellido) {
		this.apellido = apellido;
	}
	public String getContrasena() {
		return contrasena;
	}
	public void setContrasena(String contrasena) {
		this.contrasena = contrasena;
	}
	public String getConfirmacionContrasena() {
		return confirmacionContrasena;
	}
	public void setConfirmacionContrasena(String confirmacionContrasena) {
		this.confirmacionContrasena = confirmacionContrasena;
	}
	public Date getFechaDeNacimiento() {
		return fechaDeNacimiento;
	}
	public void setFechaDeNacimiento(Date fechaDeNacimiento) {
		this.fechaDeNacimiento = fechaDeNacimiento;
	}
	public Date getFechaCreacion() {
		return fechaCreacion;
	}
	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}
	public Date getFechaActualizacion() {
		return fechaActualizacion;
	}
	public void setFechaActualizacion(Date fechaActualizacion) {
		this.fechaActualizacion = fechaActualizacion;
	}
}
