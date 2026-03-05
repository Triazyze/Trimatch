package fr.trimatch.backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import fr.trimatch.backend.model.BasicShapes.Circle;
import fr.trimatch.backend.model.BasicShapes.Rectangle;
import fr.trimatch.backend.model.BasicShapes.Triangle;
import fr.trimatch.backend.model.GemLook;

// Rest Controller sert à faire des classes Spring Web
@RestController

@RequestMapping("/formes")
public class ShapeController {

    @GetMapping("/rond")
    public Circle createCircle() {
        return new Circle();
    }

    @GetMapping("/rectangle")
    public Rectangle createRectangle() {
        return new Rectangle();
    }

    @GetMapping("/triangle")
    public Triangle createTriangle() {
        return new Triangle();
    }

    @GetMapping("/gemlook")
    public GemLook createGemLook() {
        return new GemLook();
    }
}
