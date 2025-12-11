package com.basedatos2.tienda.controller;


import com.basedatos2.tienda.dto.libro.*;
import com.basedatos2.tienda.service.LibroService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@RestController
@SecurityRequirement(name = "Bearer Authentication")
@RequestMapping("/libros")
public class LibroController {
    @Autowired
    private LibroService libroService;
    /*###########
      #  ADMIN  #
      ###########*/
    //Ver un libro sin guardarlo en la base de datos. Directamente desde la Api. Admin
    @GetMapping("/admin/api/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<DatosApiLibro> consultarAPI(@PathVariable Long id){
        return ResponseEntity.ok(libroService.consultarLibroApiID(id));
    }
    //Buscar Libro Por Titulo desde la Api. ADMIN
    @GetMapping("/admin/api/buscar")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<DatosRespuestaApi> buscarPorTituloApi (@RequestParam String titulo){
        return ResponseEntity.ok(libroService.consultarLibroApiTitulo(titulo));
    }
    //Buscar Libro Por Idioma desde la Api. ADMIN
    @GetMapping("/admin/api/idioma")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<DatosRespuestaApi> buscarPorIdiomaApi (@RequestParam String idioma){
        return ResponseEntity.ok(libroService.consultarLibroApiIdioma(idioma));
    }
    //Guardar o Actualizar Libro en base de datos. ADMIN
    @PostMapping("/admin/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<DatosDetallesLibro> guardarLibro(@PathVariable Long id,
                                                            @RequestBody DatosExtraLibro datos, UriComponentsBuilder uri){
        DatosDetallesLibro datosDetallesLibro = libroService.guardarActualizarLibroStock(id, datos);
        var uriBuilder = uri.path("/libros/{id}").buildAndExpand(id).toUri();
        return ResponseEntity.created(uriBuilder).body(datosDetallesLibro);
    }
    //Obtener Todos Los Libros de la Base de Datos. ADMIN
    @GetMapping("/admin")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Page<DatosDetallesLibro>> listarLibros (@PageableDefault(size = 10,sort = {"id"}) Pageable pageable){
        return ResponseEntity.ok(libroService.obtenerTodosLibros(pageable));
    }
    //Activar libro por ID ADMIN
    @PutMapping("/admin/activar/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity activarLibro (@PathVariable Long id){
        libroService.activarlibro(id);
        return ResponseEntity.noContent().build();
    }
    //Desactivar libro por ID ADMIN
    @PutMapping("/admin/desactivar/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity desactivarLibro (@PathVariable Long id){
        libroService.desactivarlibro(id);
        return ResponseEntity.noContent().build();
    }
    //Actualizar el Stock o Precio de un Libro. ADMIN
    @PutMapping("/admin/actualizar/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<DatosDetallesLibro> actualizarLibroStockPrecio (@PathVariable Long id,
                                                                           @RequestBody DatosExtraLibro datosExtraLibro){
        return ResponseEntity.ok(libroService.actualizarLibroPrecioStock(id, datosExtraLibro));
    }
    //Listar libros Desactivados(estado=False). ADMIN
    @GetMapping("/admin/desactivados")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Page<DatosDetallesLibro>> listarDesactivados(@PageableDefault(size = 10, sort = {"id"})
                                                                        Pageable pageable){
        return ResponseEntity.ok(libroService.listarLibrosDesactivados(pageable));
    }
    //Listar libros Activados(estado=true). ADMIN
    @GetMapping("/admin/activados")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Page<DatosDetallesLibro>> listarActivados(@PageableDefault(size = 10, sort = {"id"})
                                                                       Pageable pageable){
        return ResponseEntity.ok(libroService.listarLibrosActivados(pageable));
    }
    /*##############
      #  CLIENTES  #
      ##############*/
    //Ver libro por id. CLIENTE
    @GetMapping("{id}")
    public ResponseEntity<DatosDetallesLibro> obtenerLibroID(@PathVariable Long id){
        return ResponseEntity.ok(libroService.obtenerLibroPorID(id));
    }
    //Obtener Todos Los Libros Disponibles(Con Stock y Precio). CLIENTE
    @GetMapping("/disponibles")
    public ResponseEntity<List<DatosDetallesLibro>> listarLibrosDisponibles (){
        return ResponseEntity.ok(libroService.listarLibrosDisponibles());
    }
    //Buscar Libro por Autor. CLIENTE
    @GetMapping("/autor/{id}")
    public ResponseEntity<List<DatosDetallesLibro>> buscarPorAutor(@PathVariable String id){
        return ResponseEntity.ok(libroService.buscarPorAutor(id));
    }
    //Buscar Categoria por Autor. CLIENTE
    @GetMapping("/categoria/{id}")
    public ResponseEntity<List<DatosDetallesLibro>> buscarPorCategoria(@PathVariable String id){
        return ResponseEntity.ok(libroService.buscarPorCategoria(id));
    }
    //Buscar Libro por Titulo. CLIENTE
    @GetMapping("/buscar")
    public ResponseEntity<List<DatosDetallesLibro>> buscarPorTitulo (@RequestParam String titulo){
        return ResponseEntity.ok(libroService.buscarPorTitulo(titulo));
    }
}
