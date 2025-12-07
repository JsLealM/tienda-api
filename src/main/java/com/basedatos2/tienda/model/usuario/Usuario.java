package com.basedatos2.tienda.model.usuario;


import com.basedatos2.tienda.dto.usuario.DatosRegistroUsuario;
import com.basedatos2.tienda.dto.usuario.admin.DatosAdmin;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "usuario")
public class Usuario implements UserDetails {
    @Id
    private String id;
    private String email;
    private String usuario;
    private String password;
    private RolesUsuario rol;
    private String nombre;
    private String apellido;
    private String direccion;
    private Boolean estado = true;

    public Usuario(DatosAdmin datos) {
        this.email = datos.email();
        this.rol = RolesUsuario.ADMIN;
    }

    public Usuario(DatosRegistroUsuario datos) {
        this.email = datos.email();
        this.usuario = datos.usuario();
        this.rol = RolesUsuario.CLIENTE;
        this.nombre = datos.nombre();
        this.apellido = datos.apellido();
        this.direccion = datos.direccion();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority(rol.name()));
    }

    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return UserDetails.super.isAccountNonExpired();
    }

    @Override
    public boolean isAccountNonLocked() {
        return UserDetails.super.isAccountNonLocked();
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return UserDetails.super.isCredentialsNonExpired();
    }

    @Override
    public boolean isEnabled() {
        return UserDetails.super.isEnabled();
    }
}
