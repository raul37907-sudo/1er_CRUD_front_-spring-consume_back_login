package com.omar.login.persistencia;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RolRepository  extends JpaRepository<EntityRol, Integer> {
    // Aquí puedes agregar métodos personalizados si es necesario
Optional<EntityRol> findByRol(String rol);
}
