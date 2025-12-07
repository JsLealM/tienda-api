package com.basedatos2.tienda.controller;


import com.basedatos2.tienda.dto.carrito.DatosItemCarrito;
import com.basedatos2.tienda.dto.carrito.DatosSolicitudAgregarItem;
import com.basedatos2.tienda.model.Carrito;
import com.basedatos2.tienda.model.usuario.Usuario;
import com.basedatos2.tienda.service.CarritoService;
import com.basedatos2.tienda.service.UsuarioService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
@RequestMapping("/carrito")
public class CarritoController {
    private final CarritoService carritoService;
    private final UsuarioService usuarioService;

    @GetMapping("/usuario/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Carrito> obtenerCarritoUsuario(@PathVariable String id){
        return ResponseEntity.ok(carritoService.obtenerCarritoPorUsuarioID(id));
    }

    @GetMapping("/miCarrito")
    @PreAuthorize("hasAuthority('CLIENTE')")
    public ResponseEntity<Carrito> obtenerMiCarrito(){
        Usuario usuario = usuarioService.getUsuarioAutenticado();
        return ResponseEntity.ok(carritoService.obtenerCarritoPorUsuarioID(usuario.getId()));
    }

    @PostMapping("/agregarItem")
    @PreAuthorize("hasAuthority('CLIENTE')")
    public ResponseEntity<Carrito> agregarItemCarrito(@RequestBody DatosSolicitudAgregarItem datosSolicitud,
                                                       UriComponentsBuilder uriComponentsBuilder){
        Usuario usuario = usuarioService.getUsuarioAutenticado();
        Carrito carrito = carritoService.agregarItemCarrito(new DatosItemCarrito(usuario.getId(), datosSolicitud));
        var uriBuilder = uriComponentsBuilder.path("/miCarrito").buildAndExpand(carrito.getId()).toUri();
        return ResponseEntity.created(uriBuilder).body(carrito);
    }

    @PutMapping
    @PreAuthorize("hasAuthority('CLIENTE')")
    public ResponseEntity<Carrito> actualizarCantidadItemCarrito (@RequestBody DatosSolicitudAgregarItem datosSolicitudAgregarItem){
        Usuario usuario = usuarioService.getUsuarioAutenticado();
        return ResponseEntity.ok(carritoService.actualizarCantidadItemCarrito(new DatosItemCarrito(usuario.getId(), datosSolicitudAgregarItem)));
    }

    //SOLO ADMIN
    @DeleteMapping("/usuario/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity eliminarCarritoUsuario(@PathVariable String id){
        carritoService.eliminarCarrito(id);
        return ResponseEntity.noContent().build();
    }


    @PutMapping("/eliminarItem")
    @PreAuthorize("hasAuthority('CLIENTE')")
    public ResponseEntity<Carrito> eliminarItemCarrito (@RequestBody DatosSolicitudAgregarItem datosSolicitudAgregarItem){
        Usuario usuario = usuarioService.getUsuarioAutenticado();
        return ResponseEntity.ok(carritoService.eliminarItemCarrito(new DatosItemCarrito(usuario.getId(), datosSolicitudAgregarItem)));
    }

    @PutMapping("/limpiarCarrito")
    @PreAuthorize("hasAuthority('CLIENTE')")
    public ResponseEntity<Carrito> limpiarCarrito (){
        Usuario usuario = usuarioService.getUsuarioAutenticado();
        return ResponseEntity.ok(carritoService.limpiarCarrito(usuario.getId()));
    }
}
