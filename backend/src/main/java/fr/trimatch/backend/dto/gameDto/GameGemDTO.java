package fr.trimatch.backend.dto.gameDto;

public record GameGemDTO(
        Integer row,
        Integer column,
        Integer score,
        Integer gemSkinId) {
}
