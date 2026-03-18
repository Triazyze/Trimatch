package fr.trimatch.backend.dto;

import java.util.List;

public record GemSkinDetailResponseDTO(
        Integer gemSkinId,
        String name,
        Integer shapeAmount,
        List<ShapeResponseDTO> shapes) {
}
