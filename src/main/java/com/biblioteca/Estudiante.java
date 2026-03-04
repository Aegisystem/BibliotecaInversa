package com.biblioteca;

public class Estudiante extends Usuario {
    private final String matricula;

    public Estudiante(String id, String nombre, String matricula) {
        super(id, nombre);
        this.matricula = matricula;
    }

    public String getMatricula() {
        return matricula;
    }

    @Override
    public String getTipo() {
        return "Estudiante";
    }
}
