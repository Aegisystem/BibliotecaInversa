package com.biblioteca;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Usuario {
    private final String id;
    private final String nombre;
    private final List<Prestamo> prestamos = new ArrayList<>();

    protected Usuario(String id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void agregarPrestamo(Prestamo prestamo) {
        prestamos.add(prestamo);
    }

    public List<Prestamo> getPrestamos() {
        return Collections.unmodifiableList(prestamos);
    }

    public abstract String getTipo();

    @Override
    public String toString() {
        return getTipo() + " - " + nombre + " (" + id + ")";
    }
}
