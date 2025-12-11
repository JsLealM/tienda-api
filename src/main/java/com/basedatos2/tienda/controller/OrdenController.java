package com.basedatos2.tienda.controller;

import com.basedatos2.tienda.model.Orden;
import com.basedatos2.tienda.model.usuario.DatosRegistroDireccion;
import com.basedatos2.tienda.model.usuario.Usuario;
import com.basedatos2.tienda.service.OrdenService;
import com.basedatos2.tienda.service.UsuarioService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ordenes")
@SecurityRequirement(name = "Bearer Authentication")
@RequiredArgsConstructor
public class OrdenController {

    private final OrdenService ordenService;
    private final UsuarioService usuarioService;

    @PostMapping("/crear")
    @PreAuthorize("hasAuthority('CLIENTE')")
    public ResponseEntity<Orden> crearOrden(@RequestBody DatosRegistroDireccion datos) {
        Usuario usuario = usuarioService.getUsuarioAutenticado();
        return ResponseEntity.ok(ordenService.crearOrdenDesdeCarrito(usuario.getId(), datos));
    }

    @PutMapping("/confirmarPago/{ordenID}")
    @PreAuthorize("hasAuthority('CLIENTE')")
    public ResponseEntity<Orden> confirmarPago(@PathVariable String ordenID) {
        Usuario usuario = usuarioService.getUsuarioAutenticado();
        return ResponseEntity.ok(ordenService.confirmarPago(ordenID, usuario.getId()));
    }

    @PutMapping("/cancelar/{ordenID}")
    @PreAuthorize("hasAuthority('CLIENTE')")
    public ResponseEntity<Orden> cancelarOrden(@PathVariable String ordenID) {
        Usuario usuario = usuarioService.getUsuarioAutenticado();
        return ResponseEntity.ok(ordenService.cancelarOrden(ordenID, usuario.getId()));
    }

    @GetMapping
    @PreAuthorize("hasAuthority('CLIENTE')")
    public ResponseEntity<List<Orden>> obtenerOrdenes(){
        Usuario usuario = usuarioService.getUsuarioAutenticado();
        return ResponseEntity.ok(ordenService.obtenerOrdenesDeUsuario(usuario.getId()));
    }

    @GetMapping("/admin/usuario/{usuarioID}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<List<Orden>> obtenerOrdenesUsuarioAdmin(@PathVariable String usuarioID) {
        return ResponseEntity.ok(ordenService.obtenerOrdenesDeUsuario(usuarioID));
    }
}
