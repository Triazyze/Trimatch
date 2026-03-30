package fr.trimatch.backend.model.basicShapes;

import fr.trimatch.backend.dto.shapeDto.ShapeResponseDTO;
import fr.trimatch.backend.model.skins.GemSkin;
import jakarta.persistence.*;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "shape_type")
public abstract class Shape {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String shapeName;
    private String shapeColor;
    private double x;
    private double y;

    @ManyToOne
    @JoinColumn(name = "gem_skin_id")
    private GemSkin gemSkin;

    public Shape() {
    }

    public Shape(String shapeName, String shapeColor) {
        this.shapeName = shapeName;
        this.shapeColor = shapeColor;
    }

    public Shape(String shapeName, String shapeColor, double x, double y) {
        this.shapeName = shapeName;
        this.shapeColor = shapeColor;
        this.x = x;
        this.y = y;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setShapeName(String shapeName) {
        this.shapeName = shapeName;
    }

    public String getShapeName() {
        return shapeName;
    }

    public void setShapeColor(String shapeColor) {
        this.shapeColor = shapeColor;
    }

    public String getShapeColor() {
        return shapeColor;
    }

    public void setShapePosition(double x, double y) {
        if (x < 0 || y < 0) {
            throw new IllegalArgumentException("Les coordonnées de la forme doivent etre supérieur ou égal à 0");
        } else {
            this.x = x;
            this.y = y;
        }
    }

    public ShapePosition getShapePosition() {
        return new ShapePosition(x, y);
    }

    public GemSkin getGemSkin() {
        return gemSkin;
    }

    public void setGemSkin(GemSkin gemSkin) {
        this.gemSkin = gemSkin;
    }

    public abstract String describeShape();

    public abstract double calculateShapeArea();

    public abstract double calculateShapePerimeter();

    public abstract ShapeResponseDTO buildShapeResponseDTO();

}
