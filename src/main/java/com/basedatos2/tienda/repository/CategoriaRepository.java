package com.basedatos2.tienda.repository;

import com.basedatos2.tienda.model.Carrito;
import com.basedatos2.tienda.model.libro.Categoria;
import com.basedatos2.tienda.model.usuario.Usuario;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.Optional;

public interface CategoriaRepository extends MongoRepository<Categoria, String> {

    Optional<Categoria> findByNombre(String categoria);

    @Query("{ 'nombre': { $regex: ?0, $options: 'i' } }")
    Optional<Categoria> findByNombreIgnoreCase(String nombre);
}
