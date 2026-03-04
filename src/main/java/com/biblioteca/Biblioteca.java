package com.biblioteca;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class Biblioteca {
    private final Catalogo catalogo = new Catalogo(); // composicion
    private final List<Usuario> usuarios = new ArrayList<>(); // agregacion
    private final List<Prestamo> prestamos = new ArrayList<>(); // asociacion
    private final Notificador notificador;

    public Biblioteca(Notificador notificador) {
        this.notificador = notificador;
    }

    public void registrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
        notificador.enviarMensaje("Usuario registrado: " + usuario);
    }

    public void registrarMaterial(Material material) {
        catalogo.agregar(material);
        notificador.enviarMensaje("Material registrado: " + material);
    }

    public List<Usuario> getUsuarios() {
        return Collections.unmodifiableList(usuarios);
    }

    public List<Material> getMateriales() {
        return catalogo.getMateriales();
    }

    public List<Prestamo> getPrestamos() {
        return Collections.unmodifiableList(prestamos);
    }

    public Optional<Usuario> buscarUsuario(String id) {
        return usuarios.stream()
            .filter(usuario -> usuario.getId().equalsIgnoreCase(id))
            .findFirst();
    }

    public Optional<Material> buscarMaterial(String id) {
        return catalogo.buscarPorId(id);
    }

    public boolean prestar(String idMaterial, String idUsuario) {
        Optional<Material> materialOpt = buscarMaterial(idMaterial);
        Optional<Usuario> usuarioOpt = buscarUsuario(idUsuario);

        if (materialOpt.isEmpty() || usuarioOpt.isEmpty()) {
            notificador.enviarMensaje("No se encontro material o usuario");
            return false;
        }

        Material material = materialOpt.get();
        if (!material.isDisponible()) {
            notificador.enviarMensaje("El material ya esta prestado");
            return false;
        }

        material.prestar();
        Usuario usuario = usuarioOpt.get();
        Prestamo prestamo = new Prestamo(usuario, material, LocalDate.now());
        prestamos.add(prestamo);
        usuario.agregarPrestamo(prestamo);
        notificador.enviarMensaje("Prestamo creado: " + prestamo);
        return true;
    }

    public boolean devolver(String idMaterial) {
        Optional<Prestamo> prestamoOpt = prestamos.stream()
            .filter(prestamo -> prestamo.estaActivo())
            .filter(prestamo -> prestamo.getMaterial().getId().equalsIgnoreCase(idMaterial))
            .findFirst();

        if (prestamoOpt.isEmpty()) {
            notificador.enviarMensaje("No hay prestamo activo para ese material");
            return false;
        }

        Prestamo prestamo = prestamoOpt.get();
        prestamo.cerrar(LocalDate.now());
        prestamo.getMaterial().devolver();
        notificador.enviarMensaje("Devolucion registrada: " + prestamo);
        return true;
    }
}
