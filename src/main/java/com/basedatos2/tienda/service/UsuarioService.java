package com.basedatos2.tienda.service;

import com.basedatos2.tienda.dto.usuario.DatosCliente;
import com.basedatos2.tienda.dto.usuario.DatosLoginSolicitud;
import com.basedatos2.tienda.dto.usuario.DatosRegistroUsuario;
import com.basedatos2.tienda.dto.usuario.TokenRespuesta;
import com.basedatos2.tienda.infrastructure.service.JwtService;
import com.basedatos2.tienda.model.usuario.DatosRegistroDireccion;
import com.basedatos2.tienda.model.usuario.Usuario;
import com.basedatos2.tienda.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    public TokenRespuesta iniciarSesion(DatosLoginSolicitud datos){
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(datos.email(), datos.password()));
        Optional<Usuario> usuario = usuarioRepository.findByEmail(datos.email());
        if (usuario.isEmpty() || !usuario.get().getEstado()){
            throw new RuntimeException("Usuario no Encontrado");
        }
        String token = jwtService.generateToken(usuario.get());
        return new TokenRespuesta(token);
    }

    public DatosCliente registrarCliente(DatosRegistroUsuario datos){
        Optional<Usuario> usuarioOptional = usuarioRepository.findByUsuario(datos.usuario().trim());
        Optional<Usuario> usuarioOptional1 = usuarioRepository.findByEmail(datos.email().trim());
        if (usuarioOptional.isPresent() || usuarioOptional1.isPresent()){
            throw new RuntimeException("Este Usuario o Correo ya existe");
        }
        Usuario cliente = new Usuario(datos);
        cliente.setPassword(passwordEncoder.encode(datos.password()));
        usuarioRepository.save(cliente);
        return new DatosCliente(cliente);
    }

    public void eliminarCliente (String  id){
        Optional<Usuario> usuarioOptional = usuarioRepository.findById(id);
        if (usuarioOptional.isPresent()){
            usuarioOptional.get().setEstado(false);
            usuarioRepository.save(usuarioOptional.get());
        }else {
            throw new RuntimeException("Usuario no encontrado");
        }
    }

    public Usuario getUsuarioAutenticado() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth != null && auth.getPrincipal() instanceof Usuario) {
            return (Usuario) auth.getPrincipal();
        }
        throw new RuntimeException("No se pudo identificar al usuario autenticado");
    }
}
