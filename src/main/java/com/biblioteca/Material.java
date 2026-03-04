package com.biblioteca;

public abstract class Material {
    private final String id;
    private final String titulo;
    private boolean disponible = true;

    protected Material(String id, String titulo) {
        this.id = id;
        this.titulo = titulo;
    }

    public String getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void prestar() {
        if (!disponible) {
            throw new IllegalStateException("El material no esta disponible");
        }
        disponible = false;
    }

    public void devolver() {
        disponible = true;
    }

    public abstract String getTipo();

    @Override
    public String toString() {
        String estado = disponible ? "Disponible" : "Prestado";
        return getTipo() + " - " + titulo + " (" + id + ")" + " - " + estado;
    }
}
