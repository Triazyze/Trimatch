package fr.trimatch.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import fr.trimatch.backend.dto.GemSkinCreateDTO;
import fr.trimatch.backend.dto.GemSkinResponseDTO;
import fr.trimatch.backend.dto.ShapeDTO;
import fr.trimatch.backend.model.basicShapes.*;
import fr.trimatch.backend.model.skins.GemSkin;
import fr.trimatch.backend.repository.GemSkinRepository;
import fr.trimatch.backend.repository.ShapeRepository;

@Service
public class GemSkinService {
    private final GemSkinRepository gemSkinRepository;
    private final ShapeRepository shapeRepository;
    private final ShapeService shapeService;

    public GemSkinService(GemSkinRepository gemSkinRepository, ShapeRepository shapeRepository,
            ShapeService shapeService) {
        this.gemSkinRepository = gemSkinRepository;
        this.shapeRepository = shapeRepository;
        this.shapeService = shapeService;
    }

    public List<GemSkinResponseDTO> getAll() {
        return gemSkinRepository.findAll()
                .stream()
                .map(s -> new GemSkinResponseDTO(s.getId(), s.getName(), s.getShapesAmount()))
                .toList();
    }

    public GemSkin getById(int id) {
        return gemSkinRepository.findById(id)
                .orElseThrow(() -> new IndexOutOfBoundsException("Aucun skin de gemme avec l'id: " + id));
    }

    public GemSkin createSkin(GemSkinCreateDTO GemSkinDTO) {
        if (GemSkinDTO == null || GemSkinDTO.name() == null || GemSkinDTO.name().isBlank()) {
            throw new IllegalArgumentException("Le nom du skin de la gemme est requis.");
        }
        GemSkin skin = new GemSkin();
        skin.setName(GemSkinDTO.name());
        return gemSkinRepository.save(skin);
    }

    public GemSkin updateSkin(int id, GemSkinCreateDTO GemSkinDTO) {
        if (GemSkinDTO == null || GemSkinDTO.name() == null || GemSkinDTO.name().isBlank()) {
            throw new IllegalArgumentException("Le nom du skin de la gemme est requis.");
        }
        GemSkin skin = gemSkinRepository.findById(id)
                .orElseThrow(() -> new IndexOutOfBoundsException("Aucun skin de gemme avec l'id: " + id));
        skin.setName(GemSkinDTO.name());
        return gemSkinRepository.save(skin);
    }

    public void delete(int id) {
        if (!gemSkinRepository.existsById(id)) {
            throw new IndexOutOfBoundsException("Skin de gemme introuvable");
        }
        gemSkinRepository.deleteById(id);
    }

    public GemSkin createShape(int id, ShapeDTO shapeDTO) {
        GemSkin skin = getById(id);
        Shape shape = shapeService.buildShape(shapeDTO);
        shape.setGemSkin(skin);
        skin.addShape(shape);
        return gemSkinRepository.save(skin);
    }

    public GemSkin updateShape(int id, int shapeId, ShapeDTO shapeDTO) {
        GemSkin skin = getById(id);
        Shape shape = shapeService.buildShape(shapeDTO);
        shape.setId(shapeId);
        shape.setGemSkin(skin);
        skin.updateShape(shapeId, shape);
        return gemSkinRepository.save(skin);
    }

    public void deleteShape(int id, int shapeId) {
        GemSkin skin = getById(id);
        skin.deleteShape(shapeId);
        gemSkinRepository.save(skin);
    }

    public List<Shape> getShapes(int id) {
        return getById(id).getShapes();
    }

}
