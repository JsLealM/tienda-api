package com.basedatos2.tienda.repository;

import com.basedatos2.tienda.model.usuario.RolesUsuario;
import com.basedatos2.tienda.model.usuario.Usuario;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends MongoRepository<Usuario,String>{

    Optional<Usuario> findByUsuario(@NotNull String usuario);

    Optional<Usuario> findByEmail(String trim);

    List<Usuario> findByRolAndEstadoTrue(RolesUsuario rolesUsuario);

    List<Usuario> findByRol(RolesUsuario rolesUsuario);
}
