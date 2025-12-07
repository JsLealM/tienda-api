package com.basedatos2.tienda.dto.libro;

import com.basedatos2.tienda.dto.autor.DatosApiAutor;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DatosApiLibro(
        Long id,
        @JsonProperty("title")
        String titulo,
        @JsonProperty("languages")
        List<String>idiomas,
        @JsonProperty("authors")
        List<DatosApiAutor> autores,
        @JsonProperty("formats")
        Map<String, String> formatos,
        @JsonProperty("summaries")
        List<String> descripciones,
        @JsonProperty("bookshelves")
        List<String> categoriasApi,
        @JsonProperty("download_count")
        Integer contadorVentas
) {
    @JsonIgnore
    public String getPortadaUrl(){
        return formatos.get("image/jpeg");
    }
    @JsonIgnore
    public String getDescripcion(){
        return descripciones.isEmpty()? null : descripciones.getFirst();
    }
    @JsonIgnore
    public List<String> getCategorias(){
        if (categoriasApi == null){
            return List.of();
        }
        return categoriasApi.stream().filter(categorias -> categorias.startsWith("Category: "))
                .map(categorias -> categorias.substring("Category: ".length())).toList();
    }
}
