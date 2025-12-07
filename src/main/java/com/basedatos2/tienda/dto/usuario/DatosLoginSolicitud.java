package com.basedatos2.tienda.dto.usuario;

import jakarta.validation.constraints.NotNull;

public record DatosLoginSolicitud(
        @NotNull String email,
        @NotNull String password
) {
}
