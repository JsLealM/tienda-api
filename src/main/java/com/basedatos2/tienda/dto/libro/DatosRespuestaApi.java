package com.basedatos2.tienda.dto.libro;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DatosRespuestaApi(
        @JsonProperty("results")
        List<DatosApiLibro> apiLibros
) {
}
