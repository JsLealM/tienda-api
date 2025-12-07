package com.basedatos2.tienda.dto.usuario;

import com.basedatos2.tienda.model.usuario.Usuario;

public record DatosCliente(
        String id,
        String usuario,
        String nombre
) {
    public DatosCliente(Usuario cliente) {
        this(
                cliente.getId(),
                cliente.getUsuario(),
                cliente.getNombre()
        );
    }
}
