package com.basedatos2.tienda.model.usuario;

import jakarta.validation.constraints.NotNull;

public record DatosRegistroDireccion(
        @NotNull String nombre,
        @NotNull String apellido,
        @NotNull String pais,
        @NotNull String departamento,
        @NotNull String municipio,
        @NotNull String direccion,
        @NotNull Long codigoPostal
) {
}
