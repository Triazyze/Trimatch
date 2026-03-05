package fr.trimatch.backend.model.BasicShapes;

public class Rectangle extends Shape {
    private double rectangleLength;
    private double rectangleWidth;

    // Constructeur crée à partir du constructeur mère. Utilise super.
    public Rectangle(String shapeName, String shapeColor, double x, double y, double rectangleLength, double rectangleWidth) {
        super(shapeName, shapeColor, x, y);
        this.rectangleLength = rectangleLength;
        this.rectangleWidth = rectangleWidth;
    }

    // Constructeur par défaut sans paramètres
    public Rectangle() {}

    public void setRectangleLength(double rectangleLength) {
        this.rectangleLength = rectangleLength;
    }

    public double getRectangleLength() {
        return rectangleLength;
    }

    public void setRectangleWidth(double rectangleWidth) {
        this.rectangleWidth = rectangleWidth;
    }

    public double getRectangleWidth() {
        return rectangleWidth;
    }

    @Override
    public double calculateShapeArea() {
        double area = rectangleLength * rectangleWidth;
        return area;
    }

    @Override
    public double calculateShapePerimeter() {
        double perimeter = 2 * (rectangleLength + rectangleWidth);
        return perimeter;
    }
}
