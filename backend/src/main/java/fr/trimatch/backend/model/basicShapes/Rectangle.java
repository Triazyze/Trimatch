package fr.trimatch.backend.model.basicShapes;

import fr.trimatch.backend.dto.shapeDto.ShapeResponseDTO;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("RECTANGLE")
public class Rectangle extends Shape {
    private double length;
    private double width;

    public Rectangle() {
    }

    public Rectangle(String shapeName, String shapeColor, double x, double y, double length, double width) {
        super(shapeName, shapeColor, x, y);
        setLength(length);
        setWidth(width);
    }

    public Rectangle(String shapeName, String shapeColor, double length, double width) {
        super(shapeName, shapeColor);
        setLength(length);
        setWidth(width);
    }

    public Rectangle(double length, double width) {
        setLength(length);
        setWidth(width);
    }

    public void setLength(double length) {
        if (length <= 0) {
            throw new IllegalArgumentException("Les parametres de la forme doivent etre superieur à 0");
        } else {
            this.length = length;
        }
    }

    public double getLength() {
        return length;
    }

    public void setWidth(double width) {
        if (width <= 0) {
            throw new IllegalArgumentException("Les parametres de la forme doivent etre superieur à 0");
        } else {
            this.width = width;
        }
    }

    public double getWidth() {
        return width;
    }

    @Override
    public double calculateShapeArea() {
        double area = length * width;
        return area;
    }

    @Override
    public double calculateShapePerimeter() {
        double perimeter = 2 * (length + width);
        return perimeter;
    }

    @Override
    public String describeShape() {
        return "Longueur du rectangle = " + length + " et largeur = " + width;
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
                this.getLength(),
                this.getWidth(),
                null);
        return s;
    }
}
