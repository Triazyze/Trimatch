package fr.trimatch.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import fr.trimatch.backend.dto.GemSkinCreateDTO;
import fr.trimatch.backend.dto.GemSkinResponseDTO;
import fr.trimatch.backend.dto.ShapeCreateDTO;
import fr.trimatch.backend.dto.ShapeResponseDTO;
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

    public GemSkinResponseDTO createSkin(GemSkinCreateDTO GemSkinDTO) {
        if (GemSkinDTO == null || GemSkinDTO.name() == null || GemSkinDTO.name().isBlank()) {
            throw new IllegalArgumentException("Le nom du skin de la gemme est requis.");
        }
        GemSkin skin = new GemSkin();
        skin.setName(GemSkinDTO.name());
        GemSkin saved = gemSkinRepository.save(skin);
        return saved.buildGemSkinResponseDTO();
    }

    public GemSkinResponseDTO updateSkin(int id, GemSkinCreateDTO GemSkinDTO) {
        if (GemSkinDTO == null || GemSkinDTO.name() == null || GemSkinDTO.name().isBlank()) {
            throw new IllegalArgumentException("Le nom du skin de la gemme est requis.");
        }
        GemSkin skin = gemSkinRepository.findById(id)
                .orElseThrow(() -> new IndexOutOfBoundsException("Aucun skin de gemme avec l'id: " + id));
        skin.setName(GemSkinDTO.name());
        GemSkin saved = gemSkinRepository.save(skin);
        return saved.buildGemSkinResponseDTO();
    }

    public void delete(int id) {
        if (!gemSkinRepository.existsById(id)) {
            throw new IndexOutOfBoundsException("Skin de gemme introuvable");
        }
        gemSkinRepository.deleteById(id);
    }

    public GemSkinResponseDTO createShape(int id, ShapeCreateDTO shapeDTO) {
        GemSkin skin = getById(id);
        Shape shape = shapeService.buildShape(shapeDTO);
        shape.setGemSkin(skin);
        skin.addShape(shape);
        GemSkin saved = gemSkinRepository.save(skin);
        return saved.buildGemSkinResponseDTO();
    }

    public GemSkinResponseDTO updateShape(int id, int shapeId, ShapeCreateDTO shapeDTO) {
        GemSkin skin = getById(id);
        Shape shape = shapeService.buildShape(shapeDTO);
        shape.setId(shapeId);
        shape.setGemSkin(skin);
        skin.updateShape(shapeId, shape);
        GemSkin saved = gemSkinRepository.save(skin);
        return saved.buildGemSkinResponseDTO();
    }

    public void deleteShape(int id, int shapeId) {
        GemSkin skin = getById(id);
        skin.deleteShape(shapeId);
        gemSkinRepository.save(skin);
    }

    public List<ShapeResponseDTO> getShapes(int id) {
        return getById(id).getShapes()
                .stream()
                .map(Shape::buildShapeResponseDTO)
                .toList();
    }

    public GemSkinResponseDTO getSkin(int id) {
        GemSkin skin = getById(id);
        return skin.buildGemSkinResponseDTO();
    }

}
