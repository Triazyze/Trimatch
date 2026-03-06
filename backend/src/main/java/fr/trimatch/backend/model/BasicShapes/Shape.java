package fr.trimatch.backend.model.BasicShapes;

public abstract class Shape {
    private String shapeName;
    private String shapeColor;
    private double x;
    private double y;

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
        if (x <= 0 || y <= 0) {
            throw new IllegalArgumentException("Les coordonnées de la forme doivent etre supérieur ou égal à 0");
        } else {
            this.x = x;
            this.y = y;
        }
    }

    public double getShapePositionX() {
        return x;
    }

    public double getShapePositionY() {
        return y;
    }

    public abstract String describeShape();

    public abstract double calculateShapeArea();

    public abstract double calculateShapePerimeter();
}
