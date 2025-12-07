package com.basedatos2.tienda.service;

import com.basedatos2.tienda.dto.autor.DatosApiAutor;
import com.basedatos2.tienda.dto.autor.DatosAutor;
import com.basedatos2.tienda.model.libro.Autor;
import com.basedatos2.tienda.repository.AutorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AutorService {

    @Autowired
    private AutorRepository autorRepository;

    public List<Autor> procesarAutores(List<DatosApiAutor> listaApiAutor){

        List<Autor> autores = new ArrayList<>();

        for (DatosApiAutor autor : listaApiAutor ){
            Optional<Autor> autorOptional = autorRepository
                    .findByNombreAndFechaNacimientoAndFechaFallecimiento(
                            autor.nombre(), autor.fechaNacimiento(), autor.fechaFallecimiento()
                    );
            if (autorOptional.isPresent()){
                autores.add(autorOptional.get());
            }else {
                Autor autorNuevo = autorRepository.save(new Autor(autor));
                autores.add(autorNuevo);
            }
        }
        return autores;
    }

    public List<DatosAutor> obtenerAutores() {
        return autorRepository.findAll().stream()
                .map(DatosAutor::new).collect(Collectors.toList());
    }
}
