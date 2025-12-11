package com.basedatos2.tienda.model.usuario;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Direccion {
    private String pais;
    private String departamento;
    private String municipio;
    private String direccion;
    private Long codigoPostal;

    public Direccion(DatosRegistroDireccion direccion) {
        this.pais = direccion.pais();
        this.departamento = direccion.departamento();
        this.municipio = direccion.municipio();
        this.direccion = direccion.direccion();
        this.codigoPostal = direccion.codigoPostal();
    }
}
