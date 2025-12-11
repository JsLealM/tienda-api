package com.basedatos2.tienda.repository;


import com.basedatos2.tienda.dto.libro.DatosDetallesLibro;
import com.basedatos2.tienda.model.libro.Autor;
import com.basedatos2.tienda.model.libro.Categoria;
import com.basedatos2.tienda.model.libro.Libro;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;


public interface LibroRepository extends MongoRepository<Libro, Long> {

    List<Libro> findByAutoresContaining(Autor autor);

    List<Libro> findByCategoriasContaining(Categoria categoria);

    List<Libro> findByTituloContainingIgnoreCase(String nombre);

    Optional<Libro> findByCategorias_Id(String categoriaID);

    Page<Libro> findByEstadoFalse(Pageable pageable);

    Page<Libro> findByEstadoTrue(Pageable pageable);
}
