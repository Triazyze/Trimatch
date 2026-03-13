package fr.trimatch.backend.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import fr.trimatch.backend.dto.GemSkinCreateDTO;
import fr.trimatch.backend.dto.GemSkinResponseDTO;
import fr.trimatch.backend.dto.ShapeDTO;
import fr.trimatch.backend.model.basicShapes.*;
import fr.trimatch.backend.model.skins.GemSkin;

@Service
public class GemSkinService {
    private final List<GemSkin> gemSkins = new ArrayList<>();
    private final ShapeService shapeService;
    private int nextId = 1;
    private int nextShapeId = 1;

    public GemSkinService(ShapeService shapeService) {
        this.shapeService = shapeService;
    }

    public List<GemSkinResponseDTO> getAll() {
        List<GemSkinResponseDTO> allGemSkins = new ArrayList<>();
        for (GemSkin skin : gemSkins) {
            allGemSkins.add(new GemSkinResponseDTO(skin.getId(),skin.getName(),skin.getShapesAmount()));
        }
        return allGemSkins;
    }

    private int findGemSkinIndexById(int id) {
        for (int i = 0; i < gemSkins.size(); i++) {
            if (gemSkins.get(i).getId() == id) {
                return i;
            }
        }
        throw new IndexOutOfBoundsException("Aucun skin de gemme avec l'id: " + id);
    }

    private GemSkin getById(int id) {
        for (GemSkin skin : gemSkins) {
            if (skin.getId() == id) {
                return skin;
            }
        }
        throw new IndexOutOfBoundsException("Aucun skin de gemme avec l'id: " + id);
    }

    public GemSkin createSkin(GemSkinCreateDTO GemSkinDTO) {
        if (GemSkinDTO == null || GemSkinDTO.name() == null || GemSkinDTO.name().isBlank()) {
            throw new IllegalArgumentException("Le nom du skin de la gemme est requis.");
        }
        GemSkin skin = new GemSkin();
        skin.setId(nextId++);
        skin.setName(GemSkinDTO.name());
        gemSkins.add(skin);
        return skin;
    }

    public GemSkin updateSkin(int id, GemSkinCreateDTO GemSkinDTO) {
        if (GemSkinDTO == null || GemSkinDTO.name() == null || GemSkinDTO.name().isBlank()) {
            throw new IllegalArgumentException("Le nom du skin de la gemme est requis.");
        }
        int GemSkinId = findGemSkinIndexById(id);
        GemSkin skin = gemSkins.get(GemSkinId);
        skin.setName(GemSkinDTO.name());
        gemSkins.set(GemSkinId, skin);
        return skin;
    }

    public void deleteSkin(int id) {
        gemSkins.remove(findGemSkinIndexById(id));
    }

    public GemSkin addShape(int id, ShapeDTO shapeDTO) {
        GemSkin skin = getById(id);
        Shape shape = createShape(shapeDTO);
        skin.addShape(shape);
        return skin;
    }

    public GemSkin updateShape(int id, int shapeId, ShapeDTO shapeDTO) {
        GemSkin skin = getById(id);
        Shape shape = shapeService.buildShape(shapeDTO);
        shape.setId(shapeId);
        skin.updateShape(shapeId, shape);
        return skin;
    }

    public void deleteShape(int id, int shapeId) {
        GemSkin skin = getById(id);
        skin.deleteShape(shapeId);
    }

    public List<Shape> getShapes(int id) {
        return getById(id).getShapes();
    }

    private Shape createShape(ShapeDTO shapeDTO) {
        Shape s = shapeService.buildShape(shapeDTO);
        s.setId(nextShapeId++);
        return s;
    }

    
}
