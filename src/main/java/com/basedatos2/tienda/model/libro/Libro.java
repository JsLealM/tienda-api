package com.basedatos2.tienda.model.libro;


import com.basedatos2.tienda.dto.libro.DatosApiLibro;
import com.basedatos2.tienda.dto.libro.DatosExtraLibro;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "libros")
public class Libro {
    @Id
    private Long id;
    private String titulo;
    private List<String> idiomas;
    private List<Autor> autores;
    private String portadaUrl;
    private String descripcion;
    private List<Categoria> categorias;
    private Double precio;
    private Integer stock;
    private Integer contadorVentas;
    private Boolean estado;

    public Libro(DatosApiLibro apiLibro, List<Autor> autores, List<Categoria> categorias, DatosExtraLibro datos) {
        this.id = apiLibro.id();
        this.titulo = apiLibro.titulo();
        this.idiomas = apiLibro.idiomas();
        this.autores = autores;
        this.portadaUrl = apiLibro.getPortadaUrl();
        this.descripcion = apiLibro.getDescripcion();
        this.categorias = categorias;
        this.precio = datos.precio();
        this.stock = datos.stock();
        this.contadorVentas = apiLibro.contadorVentas();
        if (datos.precio() > 0 && datos.stock() > 0){
            this.estado = true;
        }else {
            this.estado = false;
        }
    }

    public Libro(DatosApiLibro apiLibro, List<Autor> autores, List<Categoria> categorias) {
        this.id = apiLibro.id();
        this.titulo = apiLibro.titulo();
        this.idiomas = apiLibro.idiomas();
        this.autores = autores;
        this.portadaUrl = apiLibro.getPortadaUrl();
        this.descripcion = apiLibro.getDescripcion();
        this.categorias = categorias;
        this.precio = 0.0;
        this.stock = 0;
        this.contadorVentas = apiLibro.contadorVentas();
        this.estado = false;

    }

    public void actualizarInformacion(DatosApiLibro apiLibro, List<Autor> autores, List<Categoria> categorias, DatosExtraLibro datos) {
        this.titulo = apiLibro.titulo();
        this.idiomas = apiLibro.idiomas();
        this.autores = autores;
        this.portadaUrl = apiLibro.getPortadaUrl();
        this.descripcion = apiLibro.getDescripcion();
        this.categorias = categorias;
        this.precio = datos.precio();
        this.stock = datos.stock();
        this.contadorVentas = apiLibro.contadorVentas();
        if (datos.precio() > 0 && datos.stock() > 0){
            this.estado = true;
        }else {
            this.estado = false;
        }
    }
}
