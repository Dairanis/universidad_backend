package com.universidad.backend.controller;

import com.universidad.backend.model.Alumno;
import com.universidad.backend.service.AlumnoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/alumnos")
@CrossOrigin("*")
public class AlumnoController {

    private final AlumnoService alumnoService;

    public AlumnoController(AlumnoService alumnoService) {
        this.alumnoService = alumnoService;
    }

    @PostMapping
    public Alumno crear(@RequestBody Alumno alumno) {
        return alumnoService.guardar(alumno);
    }

    @GetMapping
    public List<Alumno> listar() {
        return alumnoService.listarTodos();
    }

    @GetMapping("/{id}")
    public Optional<Alumno> buscarPorId(@PathVariable Integer id) {
        return alumnoService.buscarPorId(id);
    }
}
