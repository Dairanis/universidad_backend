package com.universidad.backend.repository;

import com.universidad.backend.model.CursoAlumno;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CursoAlumnoRepository extends JpaRepository<CursoAlumno, Integer> {

    // Notas de un alumno
    List<CursoAlumno> findByAlumno_IdAlumno(Integer idAlumno);

    // Notas de un curso (todos los alumnos)
    List<CursoAlumno> findByCurso_IdCurso(Integer idCurso);
}
