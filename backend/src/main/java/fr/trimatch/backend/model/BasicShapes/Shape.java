package fr.trimatch.backend.model.BasicShapes;

public abstract class Shape {
    private String shapeName;
    private String shapeColor;
    private double x;
    private double y;

    public Shape() {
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
        this.x = x;
        this.y = y;
    }

    public double getShapePositionX() {
        return x;
    }

    public double getShapePositionY() {
        return y;
    }

    public abstract double calculateShapeArea();

    public abstract double calculateShapePerimeter();
}
