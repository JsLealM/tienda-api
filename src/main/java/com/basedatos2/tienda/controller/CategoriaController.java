package com.basedatos2.tienda.controller;

import com.basedatos2.tienda.dto.categoria.DatosCategoria;
import com.basedatos2.tienda.service.CategoriaService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@SecurityRequirement(name = "Bearer Authentication")
@RequestMapping("/categorias")
public class CategoriaController {
    @Autowired
    private CategoriaService categoriaService;

    @GetMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<List<DatosCategoria>> listarCategorias (){
        return ResponseEntity.ok(categoriaService.obtenerCategorias());
    }
}
