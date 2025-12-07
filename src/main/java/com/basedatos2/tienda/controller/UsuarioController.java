package com.basedatos2.tienda.controller;

import com.basedatos2.tienda.dto.usuario.DatosCliente;
import com.basedatos2.tienda.dto.usuario.DatosLoginSolicitud;
import com.basedatos2.tienda.dto.usuario.DatosRegistroUsuario;
import com.basedatos2.tienda.dto.usuario.TokenRespuesta;
import com.basedatos2.tienda.model.usuario.Usuario;
import com.basedatos2.tienda.service.UsuarioService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
@RequestMapping("/auth")
public class UsuarioController {

    private final UsuarioService usuarioService;

    @PostMapping("/login")
    public ResponseEntity<TokenRespuesta> iniciarSesion (@RequestBody @Valid DatosLoginSolicitud datos){
       return ResponseEntity.ok(usuarioService.iniciarSesion(datos));
    }

    @PostMapping("/register")
    public ResponseEntity<DatosCliente> registrarCliente(@RequestBody @Valid DatosRegistroUsuario datosRegistroUsuario,
                                                          UriComponentsBuilder uriComponentsBuilder){
        DatosCliente datosCliente = usuarioService.registrarCliente(datosRegistroUsuario);
        var uri = uriComponentsBuilder.path("/auth/clientes/{id}").buildAndExpand(datosCliente.id()).toUri();
        return ResponseEntity.created(uri).body(datosCliente);
    }

    @PutMapping("/eliminar")
    @PreAuthorize("hasAuthority('CLIENTE')")
    public ResponseEntity eliminarCliente (){
        Usuario usuario = usuarioService.getUsuarioAutenticado();
        usuarioService.eliminarCliente(usuario.getId());
        return ResponseEntity.noContent().build();
    }
}
