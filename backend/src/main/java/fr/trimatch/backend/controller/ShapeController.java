package fr.trimatch.backend.controller;

import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import fr.trimatch.backend.model.BasicShapes.Shape;
import fr.trimatch.backend.model.BasicShapes.Circle;
import fr.trimatch.backend.model.BasicShapes.Rectangle;
import fr.trimatch.backend.model.BasicShapes.TriangleEquilateral;

// Rest Controller sert à faire des classes Spring Web
@RestController

@RequestMapping("/shapes")
public class ShapeController {

    // Crée une liste en RAM pour le test de l'api
    private final List<Shape> shapes = new ArrayList<>();

    // 1) Route GET qui récupère les formes dans la liste shapes (Initialement vide)
    @GetMapping
    public List<Shape> getAllShapes() {
        return shapes;
    }

    // 2) Route POST qui ajouter une forme à la liste shapes
    @PostMapping
    public Shape createShape(
            @RequestParam String name,
            @RequestParam String color,
            @RequestParam(required = false) Double radius,
            @RequestParam(required = false) Double length,
            @RequestParam(required = false) Double width,
            @RequestParam(required = false) Double side) {

        Shape s;
        if (name.equalsIgnoreCase("circle")) {
            s = new Circle(name, color, radius);
        } else if (name.equalsIgnoreCase("rectangle")) {
            s = new Rectangle(name, color, length, width);
        } else if (name.equalsIgnoreCase("triangle")) {
            s = new TriangleEquilateral(name, color, side);
        } else {
            throw new IllegalArgumentException("Un type de forme doit etre précisé");
        }
        shapes.add(s);
        return s;
    }

    // 3) Route GET qui récupère la forme à l'id précisé
    @GetMapping("/{id}")
    public Shape getShapeByid(@PathVariable int id) {
        return shapes.get(id); // simplifié
    }

    // 4) Route PUT qui modifie la forme à l'id précisé
    @PutMapping("/{id}")
    public Shape updateShape(@PathVariable int id,
            @RequestParam String name,
            @RequestParam(required = false) Double radius,
            @RequestParam(required = false) Double length,
            @RequestParam(required = false) Double width,
            @RequestParam(required = false) Double side) {

        Shape sUpdate;
        if ("circle".equalsIgnoreCase(name)) {
            sUpdate = new Circle(radius);
        } else if ("rectangle".equalsIgnoreCase(name)) {
            sUpdate = new Rectangle(length, width);
        } else if ("triangle".equalsIgnoreCase(name)) {
            sUpdate = new TriangleEquilateral(side);
        } else {
            throw new IllegalArgumentException("Un type de forme doit etre précisé");
        }

        shapes.set(id, sUpdate);
        return sUpdate;
    }

    // 5) Route DELETE qui supprime la forme à l'id précisé
    @DeleteMapping("/{id}")
    public void deleteShape(@PathVariable int id) {
        shapes.remove(id);
    }
}
