package fr.trimatch.backend.service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;

import fr.trimatch.backend.dto.gemSkinDto.GemSkinCreateDTO;
import fr.trimatch.backend.dto.gemSkinDto.GemSkinDetailResponseDTO;
import fr.trimatch.backend.dto.gemSkinDto.GemSkinResponseDTO;
import fr.trimatch.backend.dto.shapeDto.ShapeCreateDTO;
import fr.trimatch.backend.dto.shapeDto.ShapeUpdateDTO;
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

    public GemSkinDetailResponseDTO getSkin(int id) {
        GemSkin skin = getById(id);
        return skin.buildGemSkinDetailResponseDTO();
    }

    // Service utilisé pour faire POST, PUT ET DELETE en une seule transaction
    public GemSkinDetailResponseDTO replaceShapes(int id, List<ShapeUpdateDTO> shapes) {
        if (shapes == null) {
            throw new IllegalArgumentException("La liste des formes ne doit pas etre vide");
        }
        GemSkin skin = getById(id);

        List<ShapeUpdateDTO> incoming = shapes;

        List<Shape> existing = skin.getShapes();
        Set<Integer> existingIds = new HashSet<>();
        for (Shape s : existing) {
            existingIds.add(s.getId());
        }

        Set<Integer> incomingIds = incoming.stream()
                .map(ShapeUpdateDTO::shapeId)
                .filter(java.util.Objects::nonNull)
                .collect(java.util.stream.Collectors.toSet());

        Set<Integer> seenIds = new HashSet<>();
        for (ShapeUpdateDTO dto : incoming) {
            Integer shapeId = dto.shapeId();
            if (shapeId != null) {
                if (!seenIds.add(shapeId)) {
                    throw new IllegalArgumentException("Id de forme dupliqué: " + shapeId);
                }
                if (!existingIds.contains(shapeId)) {
                    throw new IndexOutOfBoundsException("Aucune forme avec l'id: " + shapeId);
                }
            }

            if (dto.name() == null || dto.name().isBlank()) {
                throw new IllegalArgumentException("Le type de forme est requis");
            }
            if (dto.color() == null || dto.color().isBlank()) {
                throw new IllegalArgumentException("La couleur de la forme est requise");
            }
            if (dto.x() == null || dto.y() == null) {
                throw new IllegalArgumentException("Les coordonnées de la forme doivent etre définies");
            }
            if (dto.x() < 0 || dto.y() < 0) {
                throw new IllegalArgumentException("Les coordonnées de la forme doivent etre supérieur ou égal à 0");
            }

            String key = dto.name().toLowerCase();
            switch (key) {
                case "circle" -> {
                    if (dto.radius() == null || dto.radius() <= 0) {
                        throw new IllegalArgumentException("Rayon du cercle requis");
                    }
                }
                case "rectangle" -> {
                    if (dto.length() == null || dto.length() <= 0) {
                        throw new IllegalArgumentException("Longueur du rectangle requis");
                    }
                    if (dto.width() == null || dto.width() <= 0) {
                        throw new IllegalArgumentException("Largeur du rectangle requise");
                    }
                }
                case "triangle" -> {
                    if (dto.side() == null || dto.side() <= 0) {
                        throw new IllegalArgumentException("Côté du triangle requis");
                    }
                }
                default -> throw new IllegalArgumentException("Type de forme invalide");
            }
        }

        // Supprime les formes
        for (Shape s : existing) {
            if (!incomingIds.contains(s.getId())) {
                skin.deleteShape(s.getId());
            }
        }

        // Créer ou met à jour les formes
        for (ShapeUpdateDTO dto : incoming) {
            ShapeCreateDTO createDTO = new ShapeCreateDTO(
                    dto.name(),
                    dto.color(),
                    dto.x(),
                    dto.y(),
                    dto.radius(),
                    dto.length(),
                    dto.width(),
                    dto.side());

            Shape shape = shapeService.buildShape(createDTO);
            shape.setGemSkin(skin);

            Integer shapeId = dto.shapeId();
            if (shapeId != null) {
                shape.setId(shapeId);
                skin.updateShape(shapeId, shape);
            } else {
                skin.addShape(shape);
            }
        }

        GemSkin saved = gemSkinRepository.save(skin);
        return saved.buildGemSkinDetailResponseDTO();
    }

}
