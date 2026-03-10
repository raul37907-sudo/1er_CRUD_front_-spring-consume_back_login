package com.omar.login.configLogin;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class SecurityConfLogin implements WebMvcConfigurer {

   // @Autowired
    //private JwtFilter jwtFilter;
    //  //ya no  se utiliza autowired el  jwtFilter porque  lo  inyectamos directamente en el metodo filterChain() como parametro , asi evitamos problemas de ciclo de dependencias

 
 
    @Override
                public void addCorsMappings(CorsRegistry registry) {
                    registry.addMapping("/auth/**")
                            .allowedOrigins("http://localhost:8082") // puerto donde corre tu JSP
                            .allowedMethods("GET", "POST", "PUT", "DELETE")
                    .allowedHeaders("*") // aceptar cualquier cabecera
                     .allowCredentials(true); // permitir cookies y Authorization headers
                     }

   @Bean
public SecurityFilterChain filterChain(HttpSecurity http, JwtFilter jwtFilter) throws Exception {
    http
        .csrf(csrf -> csrf.disable())
        .authorizeHttpRequests(authz -> authz
            .requestMatchers("/auth/**").permitAll() // permitir acceso sin autenticación a estas rutas
            .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
            .requestMatchers("/usuarios/**").permitAll()
            .requestMatchers("/api/**").authenticated() // API protegida con JWT
            
            .anyRequest().authenticated())
        .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
        .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
        // l a linea anterios es importante para decirle a Spring Security que no  cree sesiones y que  cada solicitud debe ser autenticada con JWT,
        //  lo cual es esencial para una API RESTful sin estado.

    return http.build();
        }

    @Bean
    public AuthenticationManager authenticationManager(HttpSecurity http,
                                                       UserDetailsService userDetailsService,
                                                       PasswordEncoder passwordEncoder) throws Exception {
        AuthenticationManagerBuilder authBuilder =
                http.getSharedObject(AuthenticationManagerBuilder.class);
        authBuilder.userDetailsService(userDetailsService).passwordEncoder(passwordEncoder);
        return authBuilder.build();
    }

    // 🔑 Bean que faltaba  
    @Bean   
    public PasswordEncoder passwordEncoder() {   
        return new BCryptPasswordEncoder();   
    } 

}
