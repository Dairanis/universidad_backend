package com.universidad.backend.controller;

import com.universidad.backend.model.Profesor;
import com.universidad.backend.service.ProfesorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/profesores")
@CrossOrigin("*")
public class ProfesorController {

    private final ProfesorService profesorService;

    public ProfesorController(ProfesorService profesorService) {
        this.profesorService = profesorService;
    }

    @PostMapping
    public Profesor crear(@RequestBody Profesor profesor) {
        return profesorService.guardar(profesor);
    }

    @GetMapping
    public List<Profesor> listar() {
        return profesorService.listarTodos();
    }

    @GetMapping("/{id}")
    public Optional<Profesor> buscarPorId(@PathVariable Integer id) {
        return profesorService.buscarPorId(id);
    }
}
