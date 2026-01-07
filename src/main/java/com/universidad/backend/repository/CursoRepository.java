package com.universidad.backend.repository;

import com.universidad.backend.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CursoRepository extends JpaRepository<Curso, Integer> {

    // Útil para listar cursos de un profesor
    List<Curso> findByProfesor_IdProfesor(Integer idProfesor);
}
