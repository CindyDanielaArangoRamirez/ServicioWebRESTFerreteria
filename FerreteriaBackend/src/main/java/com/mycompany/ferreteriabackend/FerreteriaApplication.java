package com.mycompany.ferreteriabackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FerreteriaApplication {
    public static void main(String[] args) {
        // Esto enciende el servidor en el puerto 8080
        SpringApplication.run(FerreteriaApplication.class, args);
        System.out.println("--- SERVICIO WEB INICIADO EN EL PUERTO 8080 ---");
    }
}