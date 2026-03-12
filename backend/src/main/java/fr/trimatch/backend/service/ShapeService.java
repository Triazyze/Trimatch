package fr.trimatch.backend.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import fr.trimatch.backend.dto.ShapeDTO;
import fr.trimatch.backend.model.basicShapes.Circle;
import fr.trimatch.backend.model.basicShapes.Rectangle;
import fr.trimatch.backend.model.basicShapes.Shape;
import fr.trimatch.backend.model.basicShapes.TriangleEquilateral;

@Service
public class ShapeService {
    private final List<Shape> shapes = new ArrayList<>();

    public List<Shape> getAll() {
        return shapes;
    }

    public Shape create(ShapeDTO request) {
        if (request == null) {
            throw new IllegalArgumentException("La requete ne doit pas etre nulle");
        }
        Shape s;
        String name = request.name();
        if (name == null) {
            throw new IllegalArgumentException("Un type de forme doit etre precise");
        }

        if ("circle".equalsIgnoreCase(name)) {
            requireNonNull(request.radius(), "radius requis");
            s = new Circle(name, request.color(), request.radius());
        } else if ("rectangle".equalsIgnoreCase(name)) {
            requireNonNull(request.length(), "length requis");
            requireNonNull(request.width(), "width requis");
            s = new Rectangle(name, request.color(), request.length(), request.width());
        } else if ("triangle".equalsIgnoreCase(name)) {
            requireNonNull(request.side(), "side requis");
            s = new TriangleEquilateral(name, request.color(), request.side());
        } else {
            throw new IllegalArgumentException("Un type de forme doit etre precise");
        }

        shapes.add(s);
        return s;
    }

    public Shape getById(int id) {
        return shapes.get(id);
    }

    public Shape update(int id, ShapeDTO request) {
        if (request == null) {
            throw new IllegalArgumentException("La requete ne doit pas etre nulle");
        }
        Shape sUpdate;
        String name = request.name();
        if (name == null) {
            throw new IllegalArgumentException("Un type de forme doit etre precise");
        }

        if ("circle".equalsIgnoreCase(name)) {
            requireNonNull(request.radius(), "radius requis");
            sUpdate = new Circle(request.radius());
        } else if ("rectangle".equalsIgnoreCase(name)) {
            requireNonNull(request.length(), "length requis");
            requireNonNull(request.width(), "width requis");
            sUpdate = new Rectangle(request.length(), request.width());
        } else if ("triangle".equalsIgnoreCase(name)) {
            requireNonNull(request.side(), "side requis");
            sUpdate = new TriangleEquilateral(request.side());
        } else {
            throw new IllegalArgumentException("Un type de forme doit etre precise");
        }

        shapes.set(id, sUpdate);
        return sUpdate;
    }

    public void delete(int id) {
        shapes.remove(id);
    }

    private static void requireNonNull(Double value, String message) {
        if (value == null) {
            throw new IllegalArgumentException(message);
        }
    }
}
