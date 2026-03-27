package fr.trimatch.backend.dto;

public record ShapeUpdateDTO(
        Integer shapeId,
        String name,
        String color,
        Double x,
        Double y,
        Double radius,
        Double length,
        Double width,
        Double side) {
}
