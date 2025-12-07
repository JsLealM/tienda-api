package com.basedatos2.tienda.model.libro;


import com.basedatos2.tienda.dto.autor.DatosApiAutor;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "autores")
public class Autor {
    @Id
    private String id;
    private String nombre;
    private String fechaNacimiento;
    private String fechaFallecimiento;

    public Autor(DatosApiAutor autor) {
        this.nombre = autor.nombre();
        this.fechaNacimiento = autor.fechaNacimiento();
        this.fechaFallecimiento = autor.fechaFallecimiento();
    }
}
