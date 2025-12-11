package com.basedatos2.tienda.infrastructure.service;

import com.basedatos2.tienda.model.usuario.Usuario;
import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Date;
import java.util.Map;
import java.util.function.Function;

@Service
public class JwtService {
    @Value("${jwt.secret}")
    private String SECRET_KEY;
    private static final long TOKEN_EXPIRATION = 1000 * 60 * 60 * 24;
    private static final long REFRESH_WINDOW = 1000 * 60 * 60 * 24 * 7;

    public String generateToken(UserDetails userDetails) {
        String nombreUsuarioReal = "";
        if (userDetails instanceof Usuario) {
            nombreUsuarioReal = ((Usuario) userDetails).getUsuario();
        }
        Map<String, Object> claims = Map.of(
                "authorities", userDetails.getAuthorities()
                        .stream().map(GrantedAuthority::getAuthority).toList(),
                "usuario", nombreUsuarioReal
        );

        return generateToken(claims, userDetails.getUsername());
    }

    public String generateToken(Map<String, Object> claims, String subject){
        return Jwts.builder().setClaims(claims).setSubject(subject)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + TOKEN_EXPIRATION))
                .signWith(getSignKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    private Key getSignKey(){
        byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    private Claims getAllClaims(String token){
        try {
            return Jwts.parser()
                    .verifyWith((SecretKey) getSignKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
        }catch (ExpiredJwtException e){
            return e.getClaims();
        }catch (UnsupportedJwtException | MalformedJwtException | io.jsonwebtoken.security.SignatureException | IllegalArgumentException e){
            throw new RuntimeException("Token Invalido o Mal Formado");
        }
    }

    private <T> T getClaim(String token, Function<Claims, T> claimsMapper){
        Claims claims = getAllClaims(token);
        return claimsMapper.apply(claims);
    }

    public String getUsername(String token){
        return getClaim(token,Claims::getSubject);
    }

    public Date getExpirationDate(String token){
        return getClaim(token, Claims::getExpiration);
    }

    public boolean isTokenExpired(String token){
        return getExpirationDate(token).before(new Date());
    }

    public boolean canBeTokenRenewed (String token){
        return getExpirationDate(token).before(new Date(System.currentTimeMillis() + REFRESH_WINDOW));
    }

    public String renewToken(String token, UserDetails userDetails){

        if (!canBeTokenRenewed(token)){
            throw new RuntimeException("Token no se puede renovar");
        }
        return generateToken(userDetails);
    }

    public boolean isValidToken(String token, UserDetails userDetails){
        String username = getUsername(token);
        return username.equals(userDetails.getUsername());
    }
}
