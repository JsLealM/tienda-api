package com.basedatos2.tienda.model;


import com.basedatos2.tienda.model.usuario.Usuario;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "carritos")
public class Carrito {
    @Id
    private String id;
    private String usuarioID;
    private List<ItemCarrito> items = new ArrayList<>();
    private Double total;

    public Carrito(String usuarioID) {
        this.usuarioID = usuarioID;
    }
}
