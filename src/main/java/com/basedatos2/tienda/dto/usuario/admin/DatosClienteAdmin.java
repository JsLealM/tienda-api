package com.basedatos2.tienda.dto.usuario.admin;

import com.basedatos2.tienda.model.usuario.Usuario;

public record DatosClienteAdmin(
        String id,
        String email,
        String usuario,
        String nombre,
        Boolean estado
) {
    public DatosClienteAdmin(Usuario usuario){
        this(
                usuario.getId(),
                usuario.getEmail(),
                usuario.getUsuario(),
                usuario.getNombre(),
                usuario.getEstado()
        );
    }
}
