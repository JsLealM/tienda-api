package com.basedatos2.tienda.model;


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
    private LocalDateTime fechaCreacion;

    public Orden(String usuarioID, List<ItemOrden> itemOrdenes, Double total, EstadoOrden estadoOrden, LocalDateTime now) {
        this.usuarioID = usuarioID;
        this.items = itemOrdenes;
        this.total = total;
        this.estado = estadoOrden;
        this.fechaCreacion = now;
    }
}
