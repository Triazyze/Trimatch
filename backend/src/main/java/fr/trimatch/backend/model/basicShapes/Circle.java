package fr.trimatch.backend.model.basicShapes;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("CIRCLE")
public class Circle extends Shape {
    private double radius;

    public Circle() {
    }

    // Constructeur crée à partir du constructeur mère. Utilise super.
    public Circle(String shapeName, String shapeColor, double x, double y, double radius) {
        super(shapeName, shapeColor, x, y);
        setRadius(radius);
    }

    public Circle(String shapeName, String shapeColor, double radius) {
        super(shapeName, shapeColor);
        setRadius(radius);
    }

    // Constructeur juste avec le rayon du cercle
    public Circle(double radius) {
        setRadius(radius);
    }

    public void setRadius(double radius) {
        if (radius <= 0) {
            throw new IllegalArgumentException("Les paramètres de la forme doivent etre supérieur à 0");
        } else {
            this.radius = radius;
        }
    }

    public double getRadius() {
        return radius;
    }

    @Override
    public double calculateShapeArea() {
        double area = Math.PI * Math.pow(radius, 2);
        return area;
    }

    @Override
    public double calculateShapePerimeter() {
        double perimeter = 2 * Math.PI * radius;
        return perimeter;
    }

    @Override
    public String describeShape() {
        return "Rayon du cercle = " + radius;
    }

}
