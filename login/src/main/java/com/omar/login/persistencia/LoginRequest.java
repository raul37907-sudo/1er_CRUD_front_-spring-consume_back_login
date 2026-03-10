package com.omar.login.persistencia;

import lombok.Data;

@Data
public class LoginRequest {

    private String mail; 
    private String password;

     public LoginRequest() {

     } public LoginRequest(String mail, String password) {
         this.mail = mail;
         this.password = password; 
        }

}
