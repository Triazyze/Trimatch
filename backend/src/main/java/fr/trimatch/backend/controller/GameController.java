package fr.trimatch.backend.controller;

import org.springframework.web.bind.annotation.*;

import fr.trimatch.backend.dto.gameDto.GameGridResponseDTO;
import fr.trimatch.backend.service.GameService;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Jeu")
@RestController
@RequestMapping("/game")
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @GetMapping("/grid/{id}")
    public GameGridResponseDTO getRandomGrid(
            @RequestParam(defaultValue = "8") int rows,
            @RequestParam(defaultValue = "8") int columns,
            @PathVariable int id) {
        return gameService.getRandomGrid(rows, columns, id);
    }
}
