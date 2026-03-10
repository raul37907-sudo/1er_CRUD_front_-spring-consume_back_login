package com.omar.login.persistencia;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor // <-- Esto crea el constructor con parámetros
@NoArgsConstructor  // <-- Esto crea el constructor vacío (puedes borrar el manual si quieres)
@Table(name = "login")
public class EntityUser {
    


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    
    private Long id;  // id de la  tabla en la  base  de datos
    
@Column(nullable = false, unique = true)
private String mail;

@Column(nullable = false)
private String password;


@Column(nullable = false)
private String rol ;


public EntityUser(String mail, String password, String rol) {
    this.mail = mail;
    this.password = password;
    this.rol = rol;
}
}
