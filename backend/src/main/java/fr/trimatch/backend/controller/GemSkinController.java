package fr.trimatch.backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import fr.trimatch.backend.dto.gemSkinDto.GemSkinCreateDTO;
import fr.trimatch.backend.dto.gemSkinDto.GemSkinDetailResponseDTO;
import fr.trimatch.backend.dto.gemSkinDto.GemSkinResponseDTO;
import fr.trimatch.backend.dto.shapeDto.ShapeCreateDTO;
import fr.trimatch.backend.dto.shapeDto.ShapeUpdateDTO;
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
    public GemSkinResponseDTO createGemSkin(@RequestBody GemSkinCreateDTO request) {
        return gemSkinService.createSkin(request);
    }

    @PutMapping("/{id}")
    public GemSkinResponseDTO updateGemSkin(@PathVariable int id, @RequestBody GemSkinCreateDTO request) {
        return gemSkinService.updateSkin(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteGemSkin(@PathVariable int id) {
        gemSkinService.delete(id);
    }

    @PostMapping("/{id}/shapes")
    @ResponseStatus(HttpStatus.CREATED)
    public GemSkinResponseDTO addShapeToGemSkin(@PathVariable int id, @RequestBody ShapeCreateDTO request) {
        return gemSkinService.createShape(id, request);
    }

    @PutMapping("/{id}/shapes/{shapeId}")
    public GemSkinResponseDTO updateShapeInGemSkin(@PathVariable int id, @PathVariable int shapeId,
            @RequestBody ShapeCreateDTO request) {
        return gemSkinService.updateShape(id, shapeId, request);
    }

    @DeleteMapping("/{id}/shapes/{shapeId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteShapeInGemSkin(@PathVariable int id, @PathVariable int shapeId) {
        gemSkinService.deleteShape(id, shapeId);
    }

    @GetMapping("/{id}")
    public GemSkinDetailResponseDTO getGemSkin(@PathVariable int id) {
        return gemSkinService.getSkin(id);
    }

    @PutMapping("/{id}/shapes")
    public GemSkinDetailResponseDTO replaceShapes(
            @PathVariable int id,
            @RequestBody List<ShapeUpdateDTO> shapes) {
        return gemSkinService.replaceShapes(id, shapes);
    }

}
