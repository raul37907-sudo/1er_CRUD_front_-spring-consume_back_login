package com.omar.login.serviceLogin;

public interface ServiceLogin {

   // public boolean validarLogin(String username, String password);

    public String validarLogin(String username, String password); // es mejor que regrese un string  con el  
    //token  o  mensaje  de error ,  asoi  el  controlador decide qu e hacer  con  el  token o  con el  mensaje  de error
}
