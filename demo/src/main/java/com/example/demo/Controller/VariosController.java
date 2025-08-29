package com.example.demo.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;
import java.util.Random;

@RestController
@RequestMapping("/varios")
public class VariosController {

    @GetMapping("/aleatorio")
    public int aleatorio(@RequestParam int a, @RequestParam int b) {
        return (int) (Math.random() * 100 * 1);
    }

    //endpoint edades
    @GetMapping("/nombreedad")
    public String nombreedad(@RequestParam int a, @RequestParam String nombre) {
        return "hola " + nombre + ", tienes " + a + " años de edad";
    }

    @GetMapping("/estudiantes")
    public List<String> estudiantes() {
        return List.of("Jose", "Julian", "Jhonatan", "Caitlyn", "Jinx");
    }

    private String[] emoji = {
            "🎶", "👌", "😎", "😑"
    };

    @GetMapping("/emojis")
    public String emojis() {
        Random random = new Random();
        int index = random.nextInt(emoji.length);
        return emoji[index];

    }
}

