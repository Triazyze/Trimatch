package fr.trimatch.backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import fr.trimatch.backend.model.Rond;
import fr.trimatch.backend.model.Rectangle;
import fr.trimatch.backend.model.Triangle;

// Rest Controller sert à faire des classes Spring Web
@RestController

@RequestMapping("/formes")
public class FormeController {

    @GetMapping("/rond")
    public Rond createRond() {
        return new Rond();
    }

    @GetMapping("/rectangle")
    public Rectangle createRectangle() {
        return new Rectangle();
    }

    @GetMapping("/triangle")
    public Triangle createTriangle() {
        return new Triangle();
    }
}
