package com.basedatos2.tienda.dto.libro;

import com.basedatos2.tienda.dto.categoria.DatosCategoria;
import com.basedatos2.tienda.model.libro.Autor;
import com.basedatos2.tienda.model.libro.Categoria;
import com.basedatos2.tienda.model.libro.Libro;

import java.util.List;

public record DatosDetallesLibro(
        Long id,
        String titulo,
        List<String> idiomas,
        List<Autor> autores,
        List<Categoria> categorias,
        String descripcion,
        Double precio,
        Integer stock,
        Boolean estado,
        Integer contadorVentas,
        String portadaUrl
) {
    public DatosDetallesLibro(Libro libro) {
        this(
                libro.getId(),
                libro.getTitulo(),
                libro.getIdiomas(),
                libro.getAutores(),
                libro.getCategorias(),
                libro.getDescripcion(),
                libro.getPrecio(),
                libro.getStock(),
                libro.getEstado(),
                libro.getContadorVentas(),
                libro.getPortadaUrl()
        );
    }
}

