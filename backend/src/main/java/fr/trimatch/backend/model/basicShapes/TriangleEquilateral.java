package fr.trimatch.backend.model.basicShapes;

import fr.trimatch.backend.dto.shapeDto.ShapeResponseDTO;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("TRIANGLE")
public class TriangleEquilateral extends Shape {
    private double side;

    public TriangleEquilateral() {
    }

    public TriangleEquilateral(String shapeName, String shapeColor, double x, double y, double side) {
        super(shapeName, shapeColor, x, y);
        setSide(side);
    }

    public TriangleEquilateral(String shapeName, String shapeColor, double side) {
        super(shapeName, shapeColor);
        setSide(side);
    }

    public TriangleEquilateral(double side) {
        setSide(side);
    }

    public void setSide(double side) {
        if (side <= 0) {
            throw new IllegalArgumentException("Les parametres de la forme doivent etre superieur à 0");
        } else {
            this.side = side;
        }
    }

    public double getSide() {
        return side;
    }

    @Override
    public double calculateShapeArea() {
        double area = (side * side * Math.sqrt(3)) / 4;
        return area;
    }

    @Override
    public double calculateShapePerimeter() {
        double perimeter = 3 * side;
        return perimeter;
    }

    @Override
    public String describeShape() {
        return "Coté du triangle equilatéral = " + side;
    }

    @Override
    public ShapeResponseDTO buildShapeResponseDTO() {
        ShapeResponseDTO s = new ShapeResponseDTO(
                this.getId(),
                this.getGemSkin() != null ? this.getGemSkin().getId() : null,
                this.getShapeName(),
                this.getShapeColor(),
                this.getShapePosition().x(),
                this.getShapePosition().y(),
                null,
                null,
                null,
                this.getSide());
        return s;
    }

}
