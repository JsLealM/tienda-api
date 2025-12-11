package com.basedatos2.tienda.dto.autor;

import com.basedatos2.tienda.model.libro.Autor;

public record DatosAutor(
        String id,
        String nombre,
        String fechaNacimiento,
        String fechaFallecimiento
) {
    public DatosAutor(Autor autor){
        this(
                autor.getId(),
                autor.getNombre(),
                autor.getFechaNacimiento(),
                autor.getFechaFallecimiento()
        );
    }


}
