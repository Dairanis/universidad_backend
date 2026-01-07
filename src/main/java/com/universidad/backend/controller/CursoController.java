package com.universidad.backend.controller;

import com.universidad.backend.model.Curso;
import com.universidad.backend.service.CursoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/cursos")
@CrossOrigin("*")
public class CursoController {

    private final CursoService cursoService;

    public CursoController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    @PostMapping
    public Curso crear(@RequestBody Curso curso) {
        return cursoService.guardar(curso);
    }

    @GetMapping
    public List<Curso> listar() {
        return cursoService.listarTodos();
    }

    @GetMapping("/profesor/{idProfesor}")
    public List<Curso> listarPorProfesor(@PathVariable Integer idProfesor) {
        return cursoService.listarPorProfesor(idProfesor);
    }

    @GetMapping("/{id}")
    public Optional<Curso> buscarPorId(@PathVariable Integer id) {
        return cursoService.buscarPorId(id);
    }
}
