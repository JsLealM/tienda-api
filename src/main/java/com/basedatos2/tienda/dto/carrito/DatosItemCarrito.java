package com.basedatos2.tienda.dto.carrito;

public record DatosItemCarrito(
        String usuarioID,
        Long libroID,
        Integer cantidad
) {
    public DatosItemCarrito(String usuarioID, DatosSolicitudAgregarItem datosSolicitudAgregarItem){
        this(
                usuarioID,
                datosSolicitudAgregarItem.libroID(),
                datosSolicitudAgregarItem.cantidad()
        );
    }
}
