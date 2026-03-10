package com.omar.login.loginController;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.servlet.mvc.support.RedirectAttributes;  //   se se utiliza la instancia del objeto redirectAttributes porque ya no  se redirecciona a una vista , sino que se devuelve un json con el resultado de la operacion , asi que  no  es necesario usar el redirectAttributes para pasar mensajes de exito o error a la vista , ya que  ahora  se maneja todo a través de respuestas JSON en lugar de vistas JSP
import org.springframework.web.bind.annotation.RestController;

import com.omar.login.persistencia.EntityUser;
import com.omar.login.persistencia.UserRepository;

@CrossOrigin(origins = "http://localhost:8082")
@RestController
@RequestMapping("/auth")
public class RegistroController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public RegistroController(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/creaNuevoAcceso")
    public ResponseEntity<?> createNewAccess(@RequestBody EntityUser request) {
        String correo = request.getMail().trim().toLowerCase();

        if (userRepository.findByMail(correo).isPresent()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("success", false, "message", "El correo ya está registrado"));
        }

        String encodedPassword = passwordEncoder.encode(request.getPassword());
        EntityUser nuevo = new EntityUser(correo, encodedPassword,request.getRol().toUpperCase());
        userRepository.save(nuevo);

        return ResponseEntity.ok(Map.of("success", true, "message", "Usuario creado exitosamente"));
    }

    /*
     * otra opcion es mandar los datos por medio de una insracia y usar los getter y
     * setter patra asignar los datos
     * 
     * String encodedPassword = passwordEncoder.encode(password);
     * EntityUser nuevo = new EntityUser();
     * nuevo.setMail(mail);
     * nuevo.setPassword(encodedPassword);
     * nuevo.setRol("ROLE_" + rol.toUpperCase()); // importante para Spring Security
     * userRepository.save(nuevo);
     * redirectAttributes.addFlashAttribute("exito", "Usuario creado exitosamente");
     * return"redirect:/usuarios/login";
     */

}
