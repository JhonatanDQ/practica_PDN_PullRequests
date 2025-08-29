package com.example.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SaludarController {
     @GetMapping("/saludo")
    public String saludar(String nombre) {
         return "hola " + nombre + " Bienvenido al controlador saludo";
    }
}
