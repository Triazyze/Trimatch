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

    public List<Shape> getAll() {
        return shapes;
    }

    public Shape create(ShapeDTO request) {
        if (request == null) {
            throw new IllegalArgumentException("La requete ne doit pas etre nulle.");
        }
        String name = request.name();
        if (name == null) {
            throw new IllegalArgumentException("Un type de forme doit etre precisé.");
        }

        Shape s = createShapeSwitch(request);
        s.setId(nextId++);
        shapes.add(s);
        return s;
    }

    public Shape getById(int id) {
        return shapes.get(indexOfId(id));
    }

    public Shape update(int id, ShapeDTO request) {
        if (request == null) {
            throw new IllegalArgumentException("La requete ne doit pas etre nulle.");
        }
        String name = request.name();
        if (name == null) {
            throw new IllegalArgumentException("Un type de forme doit etre precisé.");
        }

        int index = indexOfId(id);
        Shape updated = createShapeSwitch(request);
        updated.setId(id);
        shapes.set(index, updated);
        return updated;
    }

    public void delete(int id) {
        shapes.remove(indexOfId(id));
    }

    private static void requireNonNull(Double value, String message) {
        if (value == null) {
            throw new IllegalArgumentException(message);
        }
    }

    private Shape createShapeSwitch(ShapeDTO request) {
        String key = request.name().toLowerCase();
        switch (key) {
            case "circle" -> {
                requireNonNull(request.radius(), "Rayon du cercle requis");
                return new Circle(request.name(), request.color(), request.radius());
            }
            case "rectangle" -> {
                requireNonNull(request.length(), "Longueur du rectangle requis");
                requireNonNull(request.width(), "Largeur du rectangle requise");
                return new Rectangle(request.name(), request.color(), request.length(), request.width());
            }
            case "triangle" -> {
                requireNonNull(request.side(), "Côté du triangle requis");
                return new TriangleEquilateral(request.name(), request.color(), request.side());
            }
            default -> throw new IllegalArgumentException("Un type de forme doit etre precisé.");
        }
    }

    private int indexOfId(int id) {
        for (int i = 0; i < shapes.size(); i++) {
            if (shapes.get(i).getId() == id) {
                return i;
            }
        }
        throw new IllegalArgumentException("Aucune forme avec l'id: " + id);
    }
}
