package com.omar.login.securityConf;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.omar.login.persistencia.EntityUser;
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
            EntityUser user = repo.findByMail(username) // ✅ usar la instancia inyectada
                    .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));

            return User.withUsername(user.getMail())
                       .password(user.getPassword()) // ya encriptada con BCrypt
                       .authorities(user.getRol())   // rol guardado en BD
                       .build();
        };
    }
}


