package fr.trimatch.backend.model.BasicShapes;

public class Triangle extends Shape {
    private double triangleSide;

    // Constructeur crée à partir du constructeur mère. Utilise super.
    public Triangle(String shapeName, String shapeColor, double x, double y, double triangleSide) {
        super(shapeName, shapeColor, x, y);
        this.triangleSide = triangleSide;
    }
    // Constructeur par défaut sans paramètres
    public Triangle() {}

    public void setTriangleSide(double triangleSide) {
        this.triangleSide = triangleSide;
    }

    public double getTriangleSide() {
        return triangleSide;
    }

    @Override
    public double calculateShapeArea() {
        double area = (triangleSide * triangleSide * Math.sqrt(3)) / 4;
        return area;
    }

    @Override
    public double calculateShapePerimeter() {
        double perimeter = 3 * triangleSide;
        return perimeter;
    }

}
