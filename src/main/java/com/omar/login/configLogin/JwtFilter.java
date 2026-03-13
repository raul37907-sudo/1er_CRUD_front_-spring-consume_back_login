package com.omar.login.configLogin;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.DispatcherType;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;

@Component
public class JwtFilter extends OncePerRequestFilter {

    @Value("${jwt.secret}")
    private String secretKey;

    // Rutas que NO deben pasar por el filtro JWT
    private static final String[] EXCLUDE_URLS = { "/auth/login", "/auth/creaNuevoAcceso", "/login", "/css/**",
            "/js/**", "/favicon.ico", "/WEB-INF/**" };
    private final AntPathMatcher pathMatcher = new AntPathMatcher();

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
        System.out.println("Path:***************** " + request.getRequestURI());///////////////////////////////// para debuggear las
                                                               ///////////////////////////////// rutas que llegan al
                                                               ///////////////////////////////// filtro
        // Excluir forwards internos (resolución de vistas JSP)
        if (request.getDispatcherType() == DispatcherType.FORWARD) {  
            //Esto evita que el filtro intente validar JWT en forwards internos hacia JSP.Para confirmar, imprime también el tipo de dispatcher:
            System.out.println("Skipping filter for FORWARD: " + request.getRequestURI());
           

            return true;
        }
        String path = request.getRequestURI();
        for (String pattern : EXCLUDE_URLS) {
            if (pathMatcher.match(pattern, path)) {
                return true;
            }
        }
        return false;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String path = request.getServletPath();

        // Ignorar rutas públicas
     //   if (path.startsWith("/auth/") || path.startsWith("/usuarios/")) { 
     //  rutas que  dejan pasar todo el filtro , incluso las protegidas , por eso  se comenta esta parte y se agrega la logica de exclusión en el metodo shouldNotFilter() que es el metodo correcto para esto

            if ( path.startsWith("/usuarios/login") || path.startsWith("/auth")) {
            filterChain.doFilter(request, response);
            return;
        }

        String authHeader = request.getHeader("Authorization"); 
        //  busca  el  token en  el  encabezado Authorization, que es donde el cliente debe enviar el JWT en cada solicitud protegida. El formato esperado 


        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            // No token: continuar. Si la ruta requiere autenticación, Spring Security la
            // rechazará.
            filterChain.doFilter(request, response);
            return;
        }

        String jwt = authHeader.substring(7);
        try {
            var key = Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(jwt)
                    .getBody();

            String username = claims.getSubject();
            String role = claims.get("role", String.class);

            var authorities = List.of(new SimpleGrantedAuthority(role != null ? role : "ROLE_USER"));

            var auth = new UsernamePasswordAuthenticationToken(username, null, authorities);
            SecurityContextHolder.getContext().setAuthentication(auth);

            filterChain.doFilter(request, response);
        } catch (JwtException e) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("text/plain;charset=UTF-8");
            response.getWriter().write("Token inválido o expirado");
        }
    }
}
