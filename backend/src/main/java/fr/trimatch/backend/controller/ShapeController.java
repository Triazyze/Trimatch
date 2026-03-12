package fr.trimatch.backend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import fr.trimatch.backend.dto.ShapeDTO;
import fr.trimatch.backend.model.basicShapes.Shape;
import fr.trimatch.backend.service.ShapeService;

// Rest Controller sert à faire des classes Spring Web
@RestController

@RequestMapping("/shapes")
public class ShapeController {

    private final ShapeService shapeService;

    public ShapeController(ShapeService shapeService) {
        this.shapeService = shapeService;
    }

    // 1) Route GET qui récupère les formes dans la liste shapes (Initialement vide)
    @GetMapping
    public List<Shape> getAllShapes() {
        return shapeService.getAll();
    }

    // 2) Route POST qui ajouter une forme à la liste shapes
    @PostMapping
    public Shape createShape(@RequestBody ShapeDTO request) {
        return shapeService.create(request);
    }

    // 3) Route GET qui récupère la forme à l'id précisé
    @GetMapping("/{id}")
    public Shape getShapeByid(@PathVariable int id) {
        return shapeService.getById(id);
    }

    // 4) Route PUT qui modifie la forme à l'id précisé
    @PutMapping("/{id}")
    public Shape updateShape(@PathVariable int id,
            @RequestBody ShapeDTO request) {
        return shapeService.update(id, request);
    }

    // 5) Route DELETE qui supprime la forme à l'id précisé
    @DeleteMapping("/{id}")
    public void deleteShape(@PathVariable int id) {
        shapeService.delete(id);
    }
}
