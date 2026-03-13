package fr.trimatch.backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import fr.trimatch.backend.dto.GemSkinCreateDTO;
import fr.trimatch.backend.dto.GemSkinResponseDTO;
import fr.trimatch.backend.dto.ShapeDTO;
import fr.trimatch.backend.model.basicShapes.Shape;
import fr.trimatch.backend.model.skins.GemSkin;
import fr.trimatch.backend.service.GemSkinService;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Skin de gemme")
@RestController
@RequestMapping("/gemskins")
public class GemSkinController {

    private final GemSkinService gemSkinService;

    public GemSkinController(GemSkinService gemSkinService) {
        this.gemSkinService = gemSkinService;
    }

    @GetMapping
    public List<GemSkinResponseDTO> getAllGemSkins() {
        return gemSkinService.getAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GemSkin createGemSkin(@RequestBody GemSkinCreateDTO request) {
        return gemSkinService.createSkin(request);
    }

    @PutMapping("/{id}")
    public GemSkin updateGemSkin(@PathVariable int id, @RequestBody GemSkinCreateDTO request) {
        return gemSkinService.updateSkin(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteGemSkin(@PathVariable int id) {
        gemSkinService.deleteSkin(id);
    }

    @PostMapping("/{id}/shapes")
    @ResponseStatus(HttpStatus.CREATED)
    public GemSkin addShapeToGemSkin(@PathVariable int id, @RequestBody ShapeDTO request) {
        return gemSkinService.addShape(id, request);
    }

    @PutMapping("/{id}/shapes/{shapeId}")
    public GemSkin updateShapeInGemSkin(@PathVariable int id, @PathVariable int shapeId,
            @RequestBody ShapeDTO request) {
        return gemSkinService.updateShape(id, shapeId, request);
    }

    @DeleteMapping("/{id}/shapes/{shapeId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteShapeInGemSkin(@PathVariable int id, @PathVariable int shapeId) {
        gemSkinService.deleteShape(id, shapeId);
    }

    @GetMapping("/{id}/shapes")
    public List<Shape> getShapesOfGemSkin(@PathVariable int id) {
        return gemSkinService.getShapes(id);
    }
}
