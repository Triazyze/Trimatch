package fr.trimatch.backend.dto.gameDto;

public record GameSwapRequestDTO(
        Integer row1,
        Integer col1,
        Integer row2,
        Integer col2,
        GameGridDTO grid) {
}
