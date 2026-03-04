package com.biblioteca;

public class Profesor extends Usuario {
    private final String departamento;

    public Profesor(String id, String nombre, String departamento) {
        super(id, nombre);
        this.departamento = departamento;
    }

    public String getDepartamento() {
        return departamento;
    }

    @Override
    public String getTipo() {
        return "Profesor";
    }
}
