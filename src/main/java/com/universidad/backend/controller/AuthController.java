package com.universidad.backend.controller;

import com.universidad.backend.model.Usuario;
import com.universidad.backend.repository.UsuarioRepository;
import com.universidad.backend.security.JwtUtil;
import com.universidad.backend.security.dto.*;
import org.springframework.security.authentication.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

	private final AuthenticationManager authenticationManager;
	private final UsuarioRepository usuarioRepository;

	public AuthController(AuthenticationManager authenticationManager, UsuarioRepository usuarioRepository) {
		this.authenticationManager = authenticationManager;
		this.usuarioRepository = usuarioRepository;
	}

	@PostMapping("/login")
	public LoginResponse login(@RequestBody LoginRequest request) {

	    authenticationManager.authenticate(
	        new UsernamePasswordAuthenticationToken(
	            request.getUsername(),
	            request.getPassword()
	        )
	    );

	    Usuario usuario = usuarioRepository
	        .findByUsername(request.getUsername())
	        .orElseThrow();

	    Integer idAlumno = null;
	    Integer idProfesor = null;

	    if ("ALUMNO".equals(usuario.getRol()) && usuario.getAlumno() != null) {
	        idAlumno = usuario.getAlumno().getIdAlumno();
	    }

	    if ("DOCENTE".equals(usuario.getRol()) && usuario.getProfesor() != null) {
	        idProfesor = usuario.getProfesor().getIdProfesor();
	    }

	    String token = JwtUtil.generarToken(
	        usuario.getUsername(),
	        usuario.getRol(),
	        idAlumno,
	        idProfesor
	    );

	    return new LoginResponse(token, usuario.getRol());
	}

}
