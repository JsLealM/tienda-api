package com.basedatos2.tienda.service;

import com.basedatos2.tienda.dto.categoria.DatosCategoria;
import com.basedatos2.tienda.model.libro.Categoria;
import com.basedatos2.tienda.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CategoriaService {
    @Autowired
    private CategoriaRepository categoriaRepository;

    public List<DatosCategoria> obtenerCategorias(){
        return categoriaRepository.findAll().stream()
                .map(DatosCategoria::new).collect(Collectors.toList());
    }

    public List<Categoria> procesarCategorias(List<String> nombresCategorias) {
        List<Categoria> categorias = new ArrayList<>();
        for (String nombre : nombresCategorias){
            Optional<Categoria> categoriaOptional = categoriaRepository.findByNombre(nombre);

            if (categoriaOptional.isPresent()){
                categorias.add(categoriaOptional.get());
            }else {
                Categoria nuevaCategoria = categoriaRepository.save(new Categoria(nombre));
                categorias.add(nuevaCategoria);
            }
        }
        return categorias;
    }
}
