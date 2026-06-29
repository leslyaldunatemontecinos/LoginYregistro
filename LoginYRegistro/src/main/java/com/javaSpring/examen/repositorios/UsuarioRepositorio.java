package com.javaSpring.examen.repositorios;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.javaSpring.examen.modelos.Usuario;

@Repository
public interface UsuarioRepositorio extends CrudRepository<Usuario, Long>{

Optional<Usuario> findByNombreUsuario(String nombreUsuario);

Optional<Usuario> findByCorreo(String correo);

}
