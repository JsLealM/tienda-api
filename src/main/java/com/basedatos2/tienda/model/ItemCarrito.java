package com.basedatos2.tienda.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ItemCarrito {
    private Long libroID;
    private Integer cantidad;
    private Double precioUnitario;
}
