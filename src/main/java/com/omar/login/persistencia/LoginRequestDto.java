package com.omar.login.persistencia;

import lombok.Data;
import com.fasterxml.jackson.annotation.JsonProperty;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


@Data
public class LoginRequestDto {

   @NotBlank (message = "El correo es obligatorio")
    @Email
    private String mail;

   @NotBlank
 @Size(min = 4, message = "La contraseña debe tener al menos 4 caracteres")
    private String password;

   @NotNull
   @JsonProperty("id_rol")   // opcional: mantiene el nombre id_rol en el JSON
    private Integer idRol;

   
}
