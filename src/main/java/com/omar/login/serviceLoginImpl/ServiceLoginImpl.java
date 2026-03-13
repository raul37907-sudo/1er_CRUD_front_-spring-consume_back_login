package com.omar.login.serviceLoginImpl;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.omar.login.persistencia.EntityUserLogin;
import com.omar.login.persistencia.UserRepository;
import com.omar.login.serviceLogin.ServiceLogin;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
public class ServiceLoginImpl implements ServiceLogin {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${jwt.secret}")
    private String secretKey;

    public ServiceLoginImpl(UserRepository userRepository,
                            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public String validarLogin(String mail, String password) {
        EntityUserLogin usuario = userRepository.findByMail(mail)  .orElse(null); // ✅ usar la instancia inyectada
              

        if (usuario != null && passwordEncoder.matches(password, usuario.getPassword())) {
            // Generar token JWT
            return Jwts.builder()
                    .setSubject(usuario.getMail())
                    .claim("role", usuario.getId_rol()) // usar el rol real de BD
                    .setIssuedAt(new Date())
                    .setExpiration(new Date(System.currentTimeMillis() + 3600000)) // 1 hora
                    .signWith(Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8)))
                    .compact();
        }

        return null; // ✅ solo un return aquí
    }
}





