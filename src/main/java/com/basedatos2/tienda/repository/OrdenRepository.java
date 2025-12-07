package com.basedatos2.tienda.repository;

import com.basedatos2.tienda.model.Orden;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface OrdenRepository extends MongoRepository<Orden, String> {
    List<Orden> findByUsuarioID(String usuarioID);
}
