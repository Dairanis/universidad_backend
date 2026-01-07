package com.universidad.backend.service;

import com.universidad.backend.model.CursoAlumno;
import com.universidad.backend.repository.CursoAlumnoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CursoAlumnoService {

    private final CursoAlumnoRepository cursoAlumnoRepository;

    public CursoAlumnoService(CursoAlumnoRepository cursoAlumnoRepository) {
        this.cursoAlumnoRepository = cursoAlumnoRepository;
    }

    public CursoAlumno guardar(CursoAlumno cursoAlumno) {
        cursoAlumno.setPromedio(calcularPromedio(cursoAlumno));
        return cursoAlumnoRepository.save(cursoAlumno);
    }

    public List<CursoAlumno> listarPorAlumno(Integer idAlumno) {
        return cursoAlumnoRepository.findByAlumno_IdAlumno(idAlumno);
    }

    public List<CursoAlumno> listarPorCurso(Integer idCurso) {
        return cursoAlumnoRepository.findByCurso_IdCurso(idCurso);
    }

    public Optional<CursoAlumno> buscarPorId(Integer id) {
        return cursoAlumnoRepository.findById(id);
    }

    // ---------------------
    // CALCULO DEL PROMEDIO
    // ---------------------
    private Double calcularPromedio(CursoAlumno ca) {
        double suma = 0;
        int contador = 0;

        if (ca.getPractica1() != null) { suma += ca.getPractica1(); contador++; }
        if (ca.getPractica2() != null) { suma += ca.getPractica2(); contador++; }
        if (ca.getPractica3() != null) { suma += ca.getPractica3(); contador++; }

        if (ca.getExamen1() != null) { suma += ca.getExamen1(); contador++; }
        if (ca.getExamen2() != null) { suma += ca.getExamen2(); contador++; }
        if (ca.getExamen3() != null) { suma += ca.getExamen3(); contador++; }

        if (ca.getActitudinal() != null) { suma += ca.getActitudinal(); contador++; }

        return contador > 0 ? Math.round((suma / contador) * 100.0) / 100.0 : 0.0;
    }
}
