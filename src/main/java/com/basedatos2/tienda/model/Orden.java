package com.basedatos2.tienda.model;


import com.basedatos2.tienda.model.usuario.DatosRegistroDireccion;
import com.basedatos2.tienda.model.usuario.Direccion;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "ordenes")
public class Orden {
    @Id
    private String id;
    private String usuarioID;
    private List<ItemOrden> items;
    private Double total;
    private EstadoOrden estado;
    private String nombre;
    private String apellido;
    private Direccion direccion;
    private LocalDateTime fechaCreacion;

    public Orden(String usuarioID, List<ItemOrden> itemOrdenes, Double total, EstadoOrden estadoOrden, LocalDateTime now, DatosRegistroDireccion datos) {
        this.usuarioID = usuarioID;
        this.nombre = datos.nombre();
        this.apellido = datos.apellido();
        this.items = itemOrdenes;
        this.total = total;
        this.estado = estadoOrden;
        this.fechaCreacion = now;
        this.direccion = new Direccion(datos);
    }
}
