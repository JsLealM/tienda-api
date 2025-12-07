package com.basedatos2.tienda.dto.usuario;

import jakarta.validation.constraints.NotNull;

public record DatosRegistroUsuario(
        @NotNull String email,
        @NotNull String usuario,
        @NotNull String password,
        @NotNull String nombre,
        @NotNull String apellido,
        @NotNull String direccion
){
}
