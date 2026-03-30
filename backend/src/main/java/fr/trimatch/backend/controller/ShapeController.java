package fr.trimatch.backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import fr.trimatch.backend.dto.shapeDto.ShapeCreateDTO;
import fr.trimatch.backend.dto.shapeDto.ShapeResponseDTO;
import fr.trimatch.backend.service.ShapeService;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Shapes")
@RestController
@RequestMapping("/shapes")
public class ShapeController {

    private final ShapeService shapeService;

    public ShapeController(ShapeService shapeService) {
        this.shapeService = shapeService;
    }

    // 1) Route GET qui récupère les formes dans la liste shapes (Initialement vide)
    @GetMapping
    public List<ShapeResponseDTO> getAllShapes() {
        return shapeService.getAll();
    }

    // 2) Route POST qui ajouter une forme à la liste shapes
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ShapeResponseDTO createShape(@RequestBody ShapeCreateDTO shape) {
        return shapeService.create(shape);
    }

    // 3) Route GET qui récupère la forme à l'id précisé
    @GetMapping("/{id}")
    public ShapeResponseDTO getShapeByid(@PathVariable int id) {
        return shapeService.getById(id);
    }

    // 4) Route PUT qui modifie la forme à l'id précisé
    @PutMapping("/{id}")
    public ShapeResponseDTO updateShape(@PathVariable int id, @RequestBody ShapeCreateDTO request) {
        return shapeService.update(id, request);
    }

    // 5) Route DELETE qui supprime la forme à l'id précisé
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteShape(@PathVariable int id) {
        shapeService.delete(id);
    }
}
