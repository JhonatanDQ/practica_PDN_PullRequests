package com.example.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class MathematicsController {

    // endpoint suma
    @GetMapping("/suma")
    public int sumar(@RequestParam int a,@RequestParam int b) {
        return  a + b;
    }

    @GetMapping("/resta") //Endpoint resta
    public int restar(@RequestParam int a,@RequestParam int b) {
        return a - b;
    }

    @GetMapping("/multiplicacion") //Endpoint Multiplicacion
    public int multiplicar(@RequestParam int a,@RequestParam int b) {
        return a * b;
    }

    @GetMapping("/cuadrado") //Endpoint Potencia cuadrado
    public int cuadrado(@RequestParam int a,@RequestParam int b) {
        return a * a;
    }

}
