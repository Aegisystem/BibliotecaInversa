package com.biblioteca;

public class Revista extends Material {
    private final int numero;

    public Revista(String id, String titulo, int numero) {
        super(id, titulo);
        this.numero = numero;
    }

    public int getNumero() {
        return numero;
    }

    @Override
    public String getTipo() {
        return "Revista";
    }
}
