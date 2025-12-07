package com.basedatos2.tienda.service;

import com.basedatos2.tienda.dto.usuario.DatosLoginSolicitud;
import com.basedatos2.tienda.dto.usuario.TokenRespuesta;
import com.basedatos2.tienda.dto.usuario.admin.DatosAdmin;
import com.basedatos2.tienda.dto.usuario.admin.DatosClienteAdmin;
import com.basedatos2.tienda.dto.usuario.admin.DatosRespuestaAdmin;
import com.basedatos2.tienda.infrastructure.service.JwtService;
import com.basedatos2.tienda.model.usuario.RolesUsuario;
import com.basedatos2.tienda.model.usuario.Usuario;
import com.basedatos2.tienda.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public TokenRespuesta iniciarSesion (DatosLoginSolicitud datos){
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(datos.email(), datos.password()));
        Optional<Usuario> usuario = usuarioRepository.findByEmail(datos.email().trim());
        if (usuario.isEmpty() || usuario.get().getRol() != RolesUsuario.ADMIN){
            throw new RuntimeException("Usuario no encontrado");
        }
        String token = jwtService.generateToken(usuario.get());
        return new TokenRespuesta(token);
    }

    public DatosRespuestaAdmin registrarAdmin(DatosAdmin datos){
        Optional<Usuario> usuarioOptional = usuarioRepository.findByEmail(datos.email().trim());
        if (usuarioOptional.isPresent()){
            throw new RuntimeException("Este Usuario ya existe");
        }
        Usuario admin = new Usuario(datos);
        admin.setPassword(passwordEncoder.encode(datos.password()));
        usuarioRepository.save(admin);
        return new DatosRespuestaAdmin(admin);
    }

    public List<DatosClienteAdmin> listarClientes() {
        return usuarioRepository.findByRolAndEstadoTrue(RolesUsuario.CLIENTE).stream()
                .map(DatosClienteAdmin::new).toList();
    }

    public DatosClienteAdmin obtenerClienteID(String id){
        Optional<Usuario> usuarioOptional = usuarioRepository.findById(id);
        if (usuarioOptional.isEmpty()){
            throw new RuntimeException("Usuario no encontrado");
        }
        return new DatosClienteAdmin(usuarioOptional.get());
    }

    public DatosClienteAdmin banearCliente(String id){
        Optional<Usuario> usuarioOptional = usuarioRepository.findById(id);
        if (usuarioOptional.isEmpty()){
            throw new RuntimeException("Usuario no encontrado");
        }
        Usuario usuario = usuarioOptional.get();
        usuario.setEstado(false);
        usuarioRepository.save(usuario);
        return new DatosClienteAdmin(usuario);
    }

    public DatosClienteAdmin desbanearCliente(String id){
        Optional<Usuario> usuarioOptional = usuarioRepository.findById(id);
        if (usuarioOptional.isEmpty()){
            throw new RuntimeException("Usuario no encontrado");
        }
        Usuario usuario = usuarioOptional.get();
        usuario.setEstado(true);
        usuarioRepository.save(usuario);
        return new DatosClienteAdmin(usuario);
    }
}
