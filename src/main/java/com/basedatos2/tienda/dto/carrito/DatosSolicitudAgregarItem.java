package com.basedatos2.tienda.dto.carrito;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record DatosSolicitudAgregarItem(
        @NotNull Long libroID,
        @Min(value = 1, message = "La cantidad debe ser al menos 1") Integer cantidad
) {
}
