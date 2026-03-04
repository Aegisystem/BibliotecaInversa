package com.biblioteca;

import java.time.LocalDate;

public class Prestamo {
    private final Usuario usuario;
    private final Material material;
    private final LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;

    public Prestamo(Usuario usuario, Material material, LocalDate fechaPrestamo) {
        this.usuario = usuario;
        this.material = material;
        this.fechaPrestamo = fechaPrestamo;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Material getMaterial() {
        return material;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public boolean estaActivo() {
        return fechaDevolucion == null;
    }

    public void cerrar(LocalDate fecha) {
        this.fechaDevolucion = fecha;
    }

    @Override
    public String toString() {
        String fin = fechaDevolucion == null ? "En curso" : fechaDevolucion.toString();
        return material.getTitulo() + " -> " + usuario.getNombre() + " (" + fechaPrestamo + " / " + fin + ")";
    }
}
