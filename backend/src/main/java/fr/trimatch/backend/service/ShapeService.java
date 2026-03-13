package fr.trimatch.backend.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import fr.trimatch.backend.dto.ShapeDTO;
import fr.trimatch.backend.model.basicShapes.*;

@Service
public class ShapeService {
    private final List<Shape> shapes = new ArrayList<>();
    private int nextId = 1;

    private int findShapeIndexById(int id) {
        for (int i = 0; i < shapes.size(); i++) {
            if (shapes.get(i).getId() == id) {
                return i;
            }
        }
        throw new IndexOutOfBoundsException("Forme introuvable pour l'id: " + id);
    }

    public List<Shape> getAllShapes() {
        return shapes;
    }

    public Shape create(ShapeDTO shapeDTO) {
        if (shapeDTO == null) {
            throw new IllegalArgumentException("La requete ne doit pas etre nulle");
        }
        String name = shapeDTO.name();
        if (name == null) {
            throw new IllegalArgumentException("Le type de forme est requis");
        }

        Shape s = createShapeSwitch(shapeDTO);
        s.setId(nextId++);
        shapes.add(s);
        return s;
    }

    public Shape buildShape(ShapeDTO shapeDTO) {
        if (shapeDTO == null) {
            throw new IllegalArgumentException("La requete ne doit pas etre nulle");
        }
        String name = shapeDTO.name();
        if (name == null) {
            throw new IllegalArgumentException("Le type de forme est requis");
        }
        return createShapeSwitch(shapeDTO);
    }

    public Shape getById(int id) {
        return shapes.get(findShapeIndexById(id));
    }

    public Shape update(int id, ShapeDTO shapeDTO) {
        if (shapeDTO == null) {
            throw new IllegalArgumentException("La requete ne doit pas etre nulle");
        }
        String name = shapeDTO.name();
        if (name == null) {
            throw new IllegalArgumentException("Le type de forme est requis");
        }

        Shape shape = createShapeSwitch(shapeDTO);
        shape.setId(id);
        shapes.set(findShapeIndexById(id), shape);
        return shape;
    }

    public void delete(int id) {
        shapes.remove(findShapeIndexById(id));
    }

    private static void requireNonNull(Double value, String message) {
        if (value == null) {
            throw new IllegalArgumentException(message);
        }
    }

    // Construit une forme selon le type demande
    private Shape createShapeSwitch(ShapeDTO shapeDTO) {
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
