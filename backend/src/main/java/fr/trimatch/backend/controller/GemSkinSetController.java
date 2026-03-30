package fr.trimatch.backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import fr.trimatch.backend.dto.gemSkinDto.GemSkinDetailResponseDTO;
import fr.trimatch.backend.dto.gemSkinDto.GemSkinSetCreateDTO;
import fr.trimatch.backend.dto.gemSkinDto.GemSkinSetResponseDTO;
import fr.trimatch.backend.service.GemSkinSetService;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Set de skins de gemme")
@RestController
@RequestMapping("/gemskinsets")
public class GemSkinSetController {

    private final GemSkinSetService gemSkinSetService;

    public GemSkinSetController(GemSkinSetService gemSkinSetService) {
        this.gemSkinSetService = gemSkinSetService;
    }

    @GetMapping
    public List<GemSkinSetResponseDTO> getAllGemSkinSets() {
        return gemSkinSetService.getAll();
    }

    @GetMapping("/{id}")
    public GemSkinSetResponseDTO getGemSkinSet(@PathVariable int id) {
        return gemSkinSetService.getSet(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GemSkinSetResponseDTO createGemSkinSet(@RequestBody GemSkinSetCreateDTO request) {
        return gemSkinSetService.createSet(request);
    }

    @PutMapping("/{id}")
    public GemSkinSetResponseDTO updateGemSkinSet(@PathVariable int id, @RequestBody GemSkinSetCreateDTO request) {
        return gemSkinSetService.updateSet(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteGemSkinSet(@PathVariable int id) {
        gemSkinSetService.delete(id);
    }

    @PostMapping("/{id}/gemskins/{gemSkinId}")
    @ResponseStatus(HttpStatus.CREATED)
    public GemSkinSetResponseDTO addGemSkinToSet(@PathVariable int id, @PathVariable int gemSkinId) {
        return gemSkinSetService.addGemSkin(id, gemSkinId);
    }

    @DeleteMapping("/{id}/gemskins/{gemSkinId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeGemSkinFromSet(@PathVariable int id, @PathVariable int gemSkinId) {
        gemSkinSetService.removeGemSkin(id, gemSkinId);
    }

    @GetMapping("/{id}/gemskins")
    public List<GemSkinDetailResponseDTO> getGemSkinsOfSet(@PathVariable int id) {
        return gemSkinSetService.getGemSkins(id);
    }
}
