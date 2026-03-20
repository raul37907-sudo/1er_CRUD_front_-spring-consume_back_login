package com.omar.login.loginController;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.servlet.mvc.support.RedirectAttributes;  //   se se utiliza la instancia del objeto redirectAttributes porque ya no  se redirecciona a una vista , sino que se devuelve un json con el resultado de la operacion , asi que  no  es necesario usar el redirectAttributes para pasar mensajes de exito o error a la vista , ya que  ahora  se maneja todo a través de respuestas JSON en lugar de vistas JSP
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.omar.login.persistencia.EntityRol;
import com.omar.login.persistencia.EntityUserLogin;
import com.omar.login.persistencia.LoginRequestDto;
import com.omar.login.persistencia.RolRepository;
import com.omar.login.persistencia.UserRepository;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@Slf4j
//@CrossOrigin(origins = "http://localhost:8082")
@CrossOrigin(origins = "http://:192.168.174.1")
@RestController
@RequestMapping("/auth")
public class RegistroController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final RolRepository rolRepository;

    public RegistroController(UserRepository userRepository, RolRepository rolRepository,
                              PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.rolRepository = rolRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Nota: este endpoint quedará en /auth/api/roles
    @GetMapping("/api/roles")
    public List<EntityRol> getRoles() {
        System.out.println("GET /auth/api/roles called"); // para debuggear que se llama a este endpoint
        return rolRepository.findAll();
        
    }



@PostMapping("/creaNuevoAcceso")
public ResponseEntity<?> createNewAccess(@Valid @RequestBody LoginRequestDto request, BindingResult br) {
    if (br.hasErrors()) {
        List<String> errores = br.getFieldErrors()
                                 .stream()
                                 .map(fe -> fe.getField() + ": " + fe.getDefaultMessage())
                                 .collect(Collectors.toList());
        return ResponseEntity.badRequest()
                             .body(Map.of("success", false, "message", "Datos inválidos", "errors", errores));
    }

    String correo = request.getMail().trim().toLowerCase();

    if (userRepository.findByMail(correo).isPresent()) {
        log.info("Intento de registro con correo ya existente: {}", correo);
        return ResponseEntity.badRequest()
                .body(Map.of("success", false, "message", "El correo ya está registrado"));
    }

    EntityRol rol = rolRepository.findById(request.getIdRol())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Rol inválido"));

    EntityUserLogin nuevo = new EntityUserLogin();
    nuevo.setMail(correo);
    nuevo.setPassword(passwordEncoder.encode(request.getPassword()));
    nuevo.setId_rol(rol);

    try {
        userRepository.save(nuevo);
        return ResponseEntity.ok(Map.of("success", true, "message", "Usuario creado exitosamente"));
    } catch (DataIntegrityViolationException dive) {
       log.error("Violación de integridad al guardar usuario", dive);
        return ResponseEntity.status(HttpStatus.CONFLICT)
                             .body(Map.of("success", false, "message", "Violación de integridad en la BD"));
    } catch (Exception error) {
       log.error("Error guardando usuario", error);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                             .body(Map.of("success", false, "message", "Error: " + error.getMessage()));
    }
}







}


/*
 * otra opcion es mandar los datos por medio de una instancia y usar los getter
 * y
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
