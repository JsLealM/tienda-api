package com.basedatos2.tienda.dto.libro;

import jakarta.validation.constraints.NotNull;

public record DatosExtraLibro(
        Double precio,
        Integer stock
) {
}
