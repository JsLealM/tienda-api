package com.basedatos2.tienda.dto.usuario.admin;

import com.basedatos2.tienda.model.usuario.Usuario;

public record DatosRespuestaAdmin(
        String id,
        String email
) {
    public DatosRespuestaAdmin(Usuario admin) {
        this(   admin.getId(),
                admin.getEmail());
    }
}
