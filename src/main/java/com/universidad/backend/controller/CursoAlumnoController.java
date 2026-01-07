package com.universidad.backend.controller;

import com.universidad.backend.model.CursoAlumno;
import com.universidad.backend.service.CursoAlumnoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/notas")
@CrossOrigin("*")
public class CursoAlumnoController {

    private final CursoAlumnoService cursoAlumnoService;

    public CursoAlumnoController(CursoAlumnoService cursoAlumnoService) {
        this.cursoAlumnoService = cursoAlumnoService;
    }

    // Docente registra o actualiza notas
    @PostMapping
    public CursoAlumno guardar(@RequestBody CursoAlumno cursoAlumno) {
        return cursoAlumnoService.guardar(cursoAlumno);
    }

    // Alumno ve sus notas
    @GetMapping("/alumno/{idAlumno}")
    public List<CursoAlumno> listarPorAlumno(@PathVariable Integer idAlumno) {
        return cursoAlumnoService.listarPorAlumno(idAlumno);
    }

    // Docente ve notas de un curso
    @GetMapping("/curso/{idCurso}")
    public List<CursoAlumno> listarPorCurso(@PathVariable Integer idCurso) {
        return cursoAlumnoService.listarPorCurso(idCurso);
    }

    @GetMapping("/{id}")
    public Optional<CursoAlumno> buscarPorId(@PathVariable Integer id) {
        return cursoAlumnoService.buscarPorId(id);
    }
}
