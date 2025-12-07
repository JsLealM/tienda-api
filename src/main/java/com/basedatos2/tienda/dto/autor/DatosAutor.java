package com.basedatos2.tienda.dto.autor;

import com.basedatos2.tienda.model.libro.Autor;

public record DatosAutor(
        String nombre,
        String fechaNacimiento,
        String fechaFallecimiento
) {
    public DatosAutor(Autor autor){
        this(
                autor.getNombre(),
                autor.getFechaNacimiento(),
                autor.getFechaFallecimiento()
        );
    }


}
