package fr.trimatch.backend.dto;

public record ShapeCreateDTO(
        String name,
        String color,
        Double x,
        Double y,
        Double radius,
        Double length,
        Double width,
        Double side) {
}
