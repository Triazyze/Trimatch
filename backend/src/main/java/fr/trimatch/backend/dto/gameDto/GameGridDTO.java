package fr.trimatch.backend.dto.gameDto;

import java.util.List;

public record GameGridDTO(
        Integer rows,
        Integer columns,
        List<GameGemDTO> gems) {
}
