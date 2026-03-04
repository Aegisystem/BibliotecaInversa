package com.biblioteca;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class Catalogo {
    private final List<Material> materiales = new ArrayList<>();

    public void agregar(Material material) {
        materiales.add(material);
    }

    public List<Material> getMateriales() {
        return Collections.unmodifiableList(materiales);
    }

    public Optional<Material> buscarPorId(String id) {
        return materiales.stream()
            .filter(material -> material.getId().equalsIgnoreCase(id))
            .findFirst();
    }
}
