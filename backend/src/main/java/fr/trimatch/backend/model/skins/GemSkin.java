package fr.trimatch.backend.model.skins;

import java.util.List;
import java.util.ArrayList;

import fr.trimatch.backend.dto.gemSkinDto.GemSkinDetailResponseDTO;
import fr.trimatch.backend.dto.gemSkinDto.GemSkinResponseDTO;
import fr.trimatch.backend.dto.shapeDto.ShapeResponseDTO;
import fr.trimatch.backend.model.basicShapes.*;
import jakarta.persistence.*;

@Entity
public class GemSkin {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    @OneToMany(mappedBy = "gemSkin", cascade = CascadeType.ALL, orphanRemoval = true)
    private final List<Shape> shapes = new ArrayList<>();

    @ManyToMany(mappedBy = "gemSkins")
    private List<GemSkinSet> gemSkinSets = new ArrayList<>();

    public GemSkin() {
    }

    public GemSkin(String name) {
        this.name = name;
    }

    // On ajoute la forme "s" à la liste de formes "shapes"
    public void addShape(Shape s) {
        if (s.getShapePosition().x() < 0 || s.getShapePosition().y() < 0) {
            throw new IllegalArgumentException("Les coordonnées de la forme doivent etre supérieur ou égal à 0");
        } else if (s.calculateShapeArea() <= 0 || s.calculateShapePerimeter() <= 0) {
            throw new IllegalArgumentException("Les paramètres de la forme doivent etre supérieur à 0");
        } else {
            this.shapes.add(s);
        }
    }

    // Met a jour une forme par id
    public void updateShape(int id, Shape s) {
        int shapeId = findShapeIndexById(id);
        shapes.set(shapeId, s);
    }

    // Supprime une forme par id
    public void deleteShape(int shapeId) {
        shapes.remove(findShapeIndexById(shapeId));
    }

    public List<Shape> getShapes() {
        return List.copyOf(shapes);
    }

    private int findShapeIndexById(int shapeId) {
        for (int i = 0; i < shapes.size(); i++) {
            if (shapes.get(i).getId() == shapeId) {
                return i;
            }
        }
        throw new IndexOutOfBoundsException("Aucune forme avec l'id: " + shapeId);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getShapesAmount() {
        return shapes.size();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // On parcours la liste des fomes "shapes" et on ajoute l'aire de chaque forme
    // "shape" de la liste
    public double calculateTotalArea() {
        double totalArea = 0;
        for (Shape shape : shapes) {
            totalArea += shape.calculateShapeArea();
        }
        return totalArea;
    }

    public double calculateTotalPerimeter() {
        double totalPerimeter = 0;
        for (Shape shape : shapes) {
            totalPerimeter += shape.calculateShapePerimeter();
        }
        return totalPerimeter;
    }

    public GemSkinResponseDTO buildGemSkinResponseDTO() {
        GemSkinResponseDTO s = new GemSkinResponseDTO(
                this.getId(),
                this.getName(),
                this.getShapesAmount());
        return s;
    }

    public GemSkinDetailResponseDTO buildGemSkinDetailResponseDTO() {
        List<ShapeResponseDTO> shapeDtos = this.getShapes()
                .stream()
                .map(Shape::buildShapeResponseDTO)
                .toList();
        GemSkinDetailResponseDTO s = new GemSkinDetailResponseDTO(
                this.getId(),
                this.getName(),
                this.getShapesAmount(),
                this.calculateTotalArea(),
                this.calculateTotalPerimeter(),
                shapeDtos);
        return s;
    }

    // Pour les set de skins de gemmes
    public void addToSet(GemSkinSet set) {
        if (!this.gemSkinSets.contains(set)) {
            this.gemSkinSets.add(set);
            set.getGemSkins().add(this);
        }
    }

    public void removeFromSet(GemSkinSet set) {
        if (this.gemSkinSets.remove(set)) {
            set.getGemSkins().remove(this);
        }
    }

    public List<GemSkinSet> getGemSkinSets() {
        return gemSkinSets;
    }

}
