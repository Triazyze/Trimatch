package fr.trimatch.backend.dto.gemSkinDto;

import java.util.List;

import fr.trimatch.backend.dto.shapeDto.ShapeResponseDTO;

public record GemSkinDetailResponseDTO(
        Integer gemSkinId,
        String name,
        Integer shapeAmount,
        Double totalArea,
        Double totalPerimeter,
        List<ShapeResponseDTO> shapes) {
}
