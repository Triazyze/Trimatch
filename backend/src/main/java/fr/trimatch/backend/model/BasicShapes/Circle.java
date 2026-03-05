package fr.trimatch.backend.model.BasicShapes;

public class Circle extends Shape {
    private double circleRadius;

    // Constructeur crée à partir du constructeur mère. Utilise super.
    public Circle(String shapeName, String shapeColor, double x, double y, double circleRadius) {
        super(shapeName, shapeColor, x, y);
        this.circleRadius = circleRadius;
    }
    // Constructeur par défaut sans paramètres
    public Circle() {}

    public void setCircleRadius(double circleRadius) {
        this.circleRadius = circleRadius;
    }

    public double getCircleRadius() {
        return circleRadius;
    }

    @Override
    public double calculateShapeArea() {
        double area = Math.PI * Math.pow(circleRadius, 2);
        return area;
    }

    @Override
    public double calculateShapePerimeter() {
        double perimeter = 2 * Math.PI * circleRadius;
        return perimeter;
    }
    

}
