package fr.trimatch.backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import fr.trimatch.backend.dto.GemSkinDTO;
import fr.trimatch.backend.dto.ShapeDTO;
import fr.trimatch.backend.model.basicShapes.Shape;
import fr.trimatch.backend.model.skins.GemSkin;
import fr.trimatch.backend.service.GemSkinService;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "GemSkins")
@RestController
@RequestMapping("/gemskins")
public class GemSkinController {

    private final GemSkinService gemSkinService;

    public GemSkinController(GemSkinService gemSkinService) {
        this.gemSkinService = gemSkinService;
    }

    // 1) GET /gemskins -> liste sobre (id, nb formes)
    @GetMapping
    public List<GemSkinDTO> getAllGemSkins() {
        return gemSkinService.getAllSummaries();
    }

    // 2) POST /gemskins -> creer une composition
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GemSkin createGemSkin(@RequestBody GemSkinDTO request) {
        return gemSkinService.create(request);
    }

    // 3) POST /gemskins/{id}/shapes -> ajouter une forme a une composition
    @PostMapping("/{id}/shapes")
    public GemSkin addShapeToGemSkin(@PathVariable int id, @RequestBody ShapeDTO request) {
        return gemSkinService.addShape(id, request);
    }

    // 4) GET /gemskins/{id}/shapes -> recuperer les formes d'une composition
    @GetMapping("/{id}/shapes")
    public List<Shape> getShapesOfGemSkin(@PathVariable int id) {
        return gemSkinService.getShapes(id);
    }
}
