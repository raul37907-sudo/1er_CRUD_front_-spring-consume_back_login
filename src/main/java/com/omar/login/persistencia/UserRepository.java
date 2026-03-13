package com.omar.login.persistencia;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<EntityUserLogin, Long> {
    Optional<EntityUserLogin> findByMail(String mail);
}



