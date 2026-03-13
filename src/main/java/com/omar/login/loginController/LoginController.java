package com.omar.login.loginController;

import com.omar.login.persistencia.LoginRequestDto;
import com.omar.login.persistencia.UserRepository;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
//import jakarta.servlet.http.HttpSession;// YA NO  DEPENDE DE LA SESION PARA  AUTENTICAR ,  AHORA SE USA JWT , asi que  esta importacion ya no  se usa

import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
// import org.springframework.ui.Model; ya no  se utiliza el  model porque  ya no  devolvemos una vista , 
// sino un json , asi que  el  model  no  se usa para nada en este caso
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:8082")
@RestController
@RequestMapping("/auth")
public class LoginController {

    private final AuthenticationManager authenticationManager;
    @SuppressWarnings("unused")
    private final PasswordEncoder passwordEncoder;
    @SuppressWarnings("unused")
    private final UserRepository userRepository;

    @Value("${jwt.secret}")
    private String secretKey;

    public LoginController(AuthenticationManager authenticationManager,
                           UserRepository userRepository,
                           PasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequestDto request) {
        try {
            // Autenticar credenciales con Spring Security
            @SuppressWarnings("unused")
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getMail(), request.getPassword()));

            // Generar JWT si autenticación es correcta
            String jwt = Jwts.builder()
                    .setSubject(request.getMail())
                    .claim("role", "ROLE_USER") // aquí puedes usar el rol real de tu BD  
                    .setIssuedAt(new Date())
                    .setExpiration(new Date(System.currentTimeMillis() + 3_600_000)) // 1 hora
                    .signWith(Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8)))
                    .compact();

            // Respuesta JSON
            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "message", "Login exitoso",
                    "token", jwt
            ));

        } catch (AuthenticationException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of(
                    "success", false,
                    "message", "Credenciales inválidas"
            ));
        }
    }
}

