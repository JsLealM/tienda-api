package com.basedatos2.tienda.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ItemOrden {
    private Long libroID;
    private Integer cantidad;
    private Double precioUnitario;

    public ItemOrden(ItemCarrito itemCarrito) {
        this.libroID = itemCarrito.getLibroID();
        this.cantidad = itemCarrito.getCantidad();
        this.precioUnitario = itemCarrito.getPrecioUnitario();
    }
}
