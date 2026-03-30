package fr.trimatch.backend.service;

import java.util.List;
import java.util.Objects;

import org.springframework.stereotype.Service;

import fr.trimatch.backend.dto.shapeDto.ShapeCreateDTO;
import fr.trimatch.backend.dto.shapeDto.ShapeResponseDTO;
import fr.trimatch.backend.model.basicShapes.*;
import fr.trimatch.backend.repository.ShapeRepository;

@Service
public class ShapeService {
    private final ShapeRepository shapeRepository;

    public ShapeService(ShapeRepository shapeRepository) {
        this.shapeRepository = shapeRepository;
    }

    public List<ShapeResponseDTO> getAll() {
        List<Shape> shapes = shapeRepository.findAll();
        return shapes.stream().map(Shape::buildShapeResponseDTO).toList();
    }

    public ShapeResponseDTO getById(int id) {
        Shape s = shapeRepository.findById(id).orElseThrow(() -> new IndexOutOfBoundsException("Forme introuvable"));
        return s.buildShapeResponseDTO();
    }

    public ShapeResponseDTO create(ShapeCreateDTO dto) {
        Shape s = Objects.requireNonNull(buildShape(dto));
        Shape sSaved = shapeRepository.save(s);
        return sSaved.buildShapeResponseDTO();
    }

    public ShapeResponseDTO update(int id, ShapeCreateDTO dto) {
        Shape s = shapeRepository.findById(id).orElseThrow(() -> new IndexOutOfBoundsException("Forme introuvable"));

        Shape sUpdate = Objects.requireNonNull(buildShape(dto));
        sUpdate.setId(s.getId());

        Shape sSaved = shapeRepository.save(sUpdate);
        return sSaved.buildShapeResponseDTO();
    }

    public void delete(int id) {
        if (!shapeRepository.existsById(id)) {
            throw new IndexOutOfBoundsException("Forme introuvable");
        }
        shapeRepository.deleteById(id);
    }

    private static void requireNonNull(Double value, String message) {
        if (value == null) {
            throw new IllegalArgumentException(message);
        }
    }

    // Construit une forme selon le type demande
    public Shape buildShape(ShapeCreateDTO shapeDTO) {
        if (shapeDTO == null) {
            throw new IllegalArgumentException("La requete ne doit pas etre nulle");
        }
        String name = shapeDTO.name();
        if (name == null) {
            throw new IllegalArgumentException("Le type de forme est requis");
        }
        String key = shapeDTO.name().toLowerCase();
        switch (key) {
            case "circle" -> {
                requireNonNull(shapeDTO.radius(), "Rayon du cercle requis");
                return new Circle(shapeDTO.name(), shapeDTO.color(), shapeDTO.x(), shapeDTO.y(), shapeDTO.radius());
            }
            case "rectangle" -> {
                requireNonNull(shapeDTO.length(), "Longueur du rectangle requis");
                requireNonNull(shapeDTO.width(), "Largeur du rectangle requise");
                return new Rectangle(shapeDTO.name(), shapeDTO.color(), shapeDTO.x(), shapeDTO.y(), shapeDTO.length(),
                        shapeDTO.width());
            }
            case "triangle" -> {
                requireNonNull(shapeDTO.side(), "Côté du triangle requis");
                return new TriangleEquilateral(shapeDTO.name(), shapeDTO.color(), shapeDTO.x(), shapeDTO.y(),
                        shapeDTO.side());
            }
            default -> throw new IllegalArgumentException("Type de forme invalide");
        }
    }

}
