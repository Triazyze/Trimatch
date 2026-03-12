package fr.trimatch.backend.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import fr.trimatch.backend.dto.GemSkinDTO;
import fr.trimatch.backend.dto.ShapeDTO;
import fr.trimatch.backend.model.basicShapes.*;
import fr.trimatch.backend.model.skins.GemSkin;

@Service
public class GemSkinService {
    private final List<GemSkin> gemSkins = new ArrayList<>();
    private int nextId = 1;
    private int nextShapeId = 1;

    public List<GemSkinDTO> getAllSummaries() {
        List<GemSkinDTO> summaries = new ArrayList<>();
        for (GemSkin skin : gemSkins) {
            summaries.add(new GemSkinDTO(skin.getName()));
        }
        return summaries;
    }

    public GemSkin create(GemSkinDTO request) {
        if (request == null || request.name() == null || request.name().isBlank()) {
            throw new IllegalArgumentException("Le nom du skin de la gemme est requis.");
        }
        GemSkin skin = new GemSkin();
        skin.setId(nextId++);
        skin.setName(request.name());
        gemSkins.add(skin);
        return skin;
    }

    public GemSkin addShape(int id, ShapeDTO request) {
        GemSkin skin = getById(id);
        Shape shape = createShape(request);
        skin.addShape(shape);
        return skin;
    }

    public List<Shape> getShapes(int id) {
        return getById(id).getShapes();
    }

    private GemSkin getById(int id) {
        for (GemSkin skin : gemSkins) {
            if (skin.getId() == id) {
                return skin;
            }
        }
        throw new IllegalArgumentException("Aucun GemSkin avec l'id: " + id);
    }

    private Shape createShape(ShapeDTO request) {
        if (request == null || request.name() == null) {
            throw new IllegalArgumentException("Un type de forme doit etre precise");
        }
        String key = request.name().toLowerCase();
        switch (key) {
            case "circle" -> {
                requireNonNull(request.radius(), "Rayon du cercle requis");
                Shape s = new Circle(request.name(), request.color(), request.radius());
                s.setId(nextShapeId++);
                return s;
            }
            case "rectangle" -> {
                requireNonNull(request.length(), "Longueur du rectangle requis");
                requireNonNull(request.width(), "Largeur du rectangle requise");
                Shape s = new Rectangle(request.name(), request.color(), request.length(), request.width());
                s.setId(nextShapeId++);
                return s;
            }
            case "triangle" -> {
                requireNonNull(request.side(), "Côté du triangle requis");
                Shape s = new TriangleEquilateral(request.name(), request.color(), request.side());
                s.setId(nextShapeId++);
                return s;
            }
            default -> throw new IllegalArgumentException("Un type de forme doit etre precise");
        }
    }

    private static void requireNonNull(Double value, String message) {
        if (value == null) {
            throw new IllegalArgumentException(message);
        }
    }
}
