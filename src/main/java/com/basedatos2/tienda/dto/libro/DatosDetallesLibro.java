package com.basedatos2.tienda.dto.libro;

import com.basedatos2.tienda.model.libro.Autor;
import com.basedatos2.tienda.model.libro.Libro;

import java.util.List;

public record DatosDetallesLibro(
        String titulo,
        List<String> idiomas,
        List<Autor> autores,
        String descripcion,
        Double precio,
        Integer stock,
        Integer contadorVentas
) {
    public DatosDetallesLibro(Libro libro) {
        this(
                libro.getTitulo(),
                libro.getIdiomas(),
                libro.getAutores(),
                libro.getDescripcion(),
                libro.getPrecio(),
                libro.getStock(),
                libro.getContadorVentas()
        );
    }
}

