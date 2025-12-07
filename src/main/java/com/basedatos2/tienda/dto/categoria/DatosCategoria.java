package com.basedatos2.tienda.dto.categoria;

import com.basedatos2.tienda.model.libro.Categoria;
import jakarta.validation.constraints.NotNull;

public record DatosCategoria(
        String id,
        @NotNull String nombre
) {
    public DatosCategoria (Categoria categoria){
        this(
                categoria.getId(),
                categoria.getNombre()
        );
    }
}
