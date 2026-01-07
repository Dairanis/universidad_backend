package com.universidad.backend.service;

import com.universidad.backend.model.Profesor;
import com.universidad.backend.repository.ProfesorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProfesorService {

    private final ProfesorRepository profesorRepository;

    public ProfesorService(ProfesorRepository profesorRepository) {
        this.profesorRepository = profesorRepository;
    }

    public Profesor guardar(Profesor profesor) {
        return profesorRepository.save(profesor);
    }

    public List<Profesor> listarTodos() {
        return profesorRepository.findAll();
    }

    public Optional<Profesor> buscarPorId(Integer id) {
        return profesorRepository.findById(id);
    }
}
