package fr.trimatch.backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import fr.trimatch.backend.model.BasicShapes.Circle;
import fr.trimatch.backend.model.BasicShapes.Rectangle;
import fr.trimatch.backend.model.BasicShapes.TriangleEquilateral;
import fr.trimatch.backend.model.GemLook;

// Rest Controller sert à faire des classes Spring Web
@RestController

@RequestMapping("/formes")
public class ShapeController {

    @GetMapping("/rond")
    public Circle createCircle() {
        return new Circle(4);
    }

    @GetMapping("/rectangle")
    public Rectangle createRectangle() {
        return new Rectangle(5,8);
    }

    @GetMapping("/triangle")
    public TriangleEquilateral createTriangle() {
        return new TriangleEquilateral(7);
    }

    @GetMapping("/gemlook")
    public GemLook createGemLook() {
        return new GemLook();
    }
}
