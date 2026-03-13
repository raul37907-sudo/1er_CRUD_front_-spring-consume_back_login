package com.omar.login.securityConf;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.omar.login.persistencia.EntityUserLogin;
import com.omar.login.persistencia.UserRepository;

@Configuration
public class UserDetailsServiceConfig {

    private final UserRepository repo;

    public UserDetailsServiceConfig(UserRepository repo) {
        this.repo = repo;
    }

    @Bean
    public UserDetailsService userDetailsService() {
        return username -> {
            EntityUserLogin user = repo.findByMail(username) // ✅ usar la instancia inyectada
                    .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));

            return User.withUsername(user.getMail())
                       .password(user.getPassword()) // ya encriptada con BCrypt
                       .authorities(user.getId_rol().getRol())   // rol guardado en BD pero  como  llega un int  se convierte a String para que Spring Security lo entienda como autoridad
                       //.roles(user.getRol().getRol()) // si quieres usar roles en lugar de authorities, pero recuerda que Spring Security espera "ROLE_" como prefijo para roles
                       .build();
        };
    }
}


