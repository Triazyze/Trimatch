package fr.trimatch.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import fr.trimatch.backend.dto.ShapeDTO;
import fr.trimatch.backend.model.basicShapes.*;
import fr.trimatch.backend.repository.ShapeRepository;

@Service
public class ShapeService {
    private final ShapeRepository shapeRepository;

    public ShapeService(ShapeRepository shapeRepository) {
        this.shapeRepository = shapeRepository;
    }

    public List<Shape> getAll() {
        return shapeRepository.findAll();
    }

    public Shape getById(int id) {
        return shapeRepository.findById(id).orElseThrow(() -> new IndexOutOfBoundsException("Forme introuvable"));
    }

    public Shape create(ShapeDTO shapeDTO) {
        Shape s = buildShape(shapeDTO);
        return shapeRepository.save(s);
    }

    public Shape update(int id, ShapeDTO shapeDTO) {
        Shape s = shapeRepository.findById(id).orElseThrow(() -> new IndexOutOfBoundsException("Forme introuvable"));
        Shape sUpdate = buildShape(shapeDTO);
        sUpdate.setId(s.getId());

        return shapeRepository.save(sUpdate);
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
    public Shape buildShape(ShapeDTO shapeDTO) {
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
                return new Circle(shapeDTO.name(), shapeDTO.color(), shapeDTO.radius());
            }
            case "rectangle" -> {
                requireNonNull(shapeDTO.length(), "Longueur du rectangle requis");
                requireNonNull(shapeDTO.width(), "Largeur du rectangle requise");
                return new Rectangle(shapeDTO.name(), shapeDTO.color(), shapeDTO.length(), shapeDTO.width());
            }
            case "triangle" -> {
                requireNonNull(shapeDTO.side(), "Côté du triangle requis");
                return new TriangleEquilateral(shapeDTO.name(), shapeDTO.color(), shapeDTO.side());
            }
            default -> throw new IllegalArgumentException("Type de forme invalide");
        }
    }

}
