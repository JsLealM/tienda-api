package com.basedatos2.tienda.controller;

import com.basedatos2.tienda.dto.usuario.DatosLoginSolicitud;
import com.basedatos2.tienda.dto.usuario.TokenRespuesta;
import com.basedatos2.tienda.dto.usuario.admin.DatosAdmin;
import com.basedatos2.tienda.dto.usuario.admin.DatosClienteAdmin;
import com.basedatos2.tienda.dto.usuario.admin.DatosRespuestaAdmin;
import com.basedatos2.tienda.service.AdminService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@RestController
@RequestMapping("/admin")
@SecurityRequirement(name = "Bearer Authentication")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @PostMapping("/login")
    public ResponseEntity<TokenRespuesta> iniciarSesion (@RequestBody @Valid DatosLoginSolicitud datosAdmin){
        return ResponseEntity.ok(adminService.iniciarSesion(datosAdmin));
    }


    @PostMapping("/register")
    //@PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<DatosRespuestaAdmin> registrar (@RequestBody @Valid DatosAdmin datos,
                                                           UriComponentsBuilder uriComponentsBuilder){
        DatosRespuestaAdmin datosAdmin = adminService.registrarAdmin(datos);
        var uriBuilder = uriComponentsBuilder.path("/auth/admin/{id}").buildAndExpand(datosAdmin.id()).toUri();
        return ResponseEntity.created(uriBuilder).body(datosAdmin);
    }

    @GetMapping("/clientes")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<List<DatosClienteAdmin>> listarClientes(){
        return ResponseEntity.ok(adminService.listarClientes());
    }

    @GetMapping("/clientes/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<DatosClienteAdmin> obtenerClienteID(@PathVariable String id){
        return ResponseEntity.ok(adminService.obtenerClienteID(id));
    }

    @PutMapping("/clientes/banear/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<DatosClienteAdmin> banearCliente(@PathVariable String id){
        return ResponseEntity.ok(adminService.banearCliente(id));
    }

    @PutMapping("/clientes/desbanear/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<DatosClienteAdmin> desbanearCliente(@PathVariable String id){
        return ResponseEntity.ok(adminService.desbanearCliente(id));
    }
}
