package com.basedatos2.tienda.dto.autor;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DatosApiAutor(
        @JsonProperty("name")  String nombre,
        @JsonProperty("birth_year")  String fechaNacimiento,
        @JsonProperty("death_year")  String fechaFallecimiento
) {
}
