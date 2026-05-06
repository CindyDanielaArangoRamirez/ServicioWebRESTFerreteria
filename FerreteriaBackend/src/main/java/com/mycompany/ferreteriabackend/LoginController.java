package com.mycompany.ferreteriabackend;

import com.mycompany.model.Usuario;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.HashMap;
import java.util.Map;

/**
 * Servicio Web para la autenticación de usuarios.
 * @author Cindy Arango
 */
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") // Permite la conexión desde React
public class LoginController {

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Usuario credenciales) {
        Map<String, Object> response = new HashMap<>();

        // REQUISITO: Validar usuario y contraseña
        if ("admin".equals(credenciales.getNombreUsuario()) && "12345".equals(credenciales.getPassword())) {
            response.put("status", "success");
            response.put("mensaje", "Autenticación satisfactoria");
            return ResponseEntity.ok(response);
        } else {
            response.put("status", "error");
            response.put("mensaje", "Error en la autenticación");
            return ResponseEntity.status(401).body(response);
        }
    }
}