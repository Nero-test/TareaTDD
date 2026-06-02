package org.clases.tareatdd;

public record ProductoDTO(
        String codigo,
        String nombre,
        int stock,
        int precio,
        String rut,
        String email
) {}
