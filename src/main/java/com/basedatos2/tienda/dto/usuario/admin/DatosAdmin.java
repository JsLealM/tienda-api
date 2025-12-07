package com.basedatos2.tienda.dto.usuario.admin;

import jakarta.validation.constraints.NotNull;

public record DatosAdmin(
        @NotNull String email,
        @NotNull String password
) {
}
