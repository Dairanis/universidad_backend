package com.universidad.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "curso_alumno")
public class CursoAlumno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_curso_alumno")
    private Integer idCursoAlumno;

    @ManyToOne
    @JoinColumn(name = "id_alumno", nullable = false)
    private Alumno alumno;

    @ManyToOne
    @JoinColumn(name = "id_curso", nullable = false)
    private Curso curso;

    private Double practica1;
    private Double practica2;
    private Double practica3;

    private Double examen1;
    private Double examen2;
    private Double examen3;

    private Double actitudinal;

    private Double promedio;

    // Getters y Setters

    public Integer getIdCursoAlumno() {
        return idCursoAlumno;
    }

    public void setIdCursoAlumno(Integer idCursoAlumno) {
        this.idCursoAlumno = idCursoAlumno;
    }

    public Alumno getAlumno() {
        return alumno;
    }

    public void setAlumno(Alumno alumno) {
        this.alumno = alumno;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    public Double getPractica1() {
        return practica1;
    }

    public void setPractica1(Double practica1) {
        this.practica1 = practica1;
    }

    public Double getPractica2() {
        return practica2;
    }

    public void setPractica2(Double practica2) {
        this.practica2 = practica2;
    }

    public Double getPractica3() {
        return practica3;
    }

    public void setPractica3(Double practica3) {
        this.practica3 = practica3;
    }

    public Double getExamen1() {
        return examen1;
    }

    public void setExamen1(Double examen1) {
        this.examen1 = examen1;
    }

    public Double getExamen2() {
        return examen2;
    }

    public void setExamen2(Double examen2) {
        this.examen2 = examen2;
    }

    public Double getExamen3() {
        return examen3;
    }

    public void setExamen3(Double examen3) {
        this.examen3 = examen3;
    }

    public Double getActitudinal() {
        return actitudinal;
    }

    public void setActitudinal(Double actitudinal) {
        this.actitudinal = actitudinal;
    }

    public Double getPromedio() {
        return promedio;
    }

    public void setPromedio(Double promedio) {
        this.promedio = promedio;
    }
}
