package fr.trimatch.backend.dto.gameDto;

import java.util.List;

public record GameGridResponseDTO(
        Integer rows,
        Integer columns,
        List<GameGemResponseDTO> gems) {
}
