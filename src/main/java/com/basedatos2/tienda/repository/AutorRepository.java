package com.basedatos2.tienda.repository;

import com.basedatos2.tienda.model.libro.Autor;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface AutorRepository extends MongoRepository<Autor, String> {

    Optional<Autor> findByNombreAndFechaNacimientoAndFechaFallecimiento(@NotNull String nombre, @NotNull String s, @NotNull String s1);
}
