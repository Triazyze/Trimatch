package fr.trimatch.backend.dto.shapeDto;

public record ShapeResponseDTO(
        Integer shapeId,
        Integer gemSkinId,
        String name,
        String color,
        Double x,
        Double y,
        Double radius,
        Double length,
        Double width,
        Double side) {
}
