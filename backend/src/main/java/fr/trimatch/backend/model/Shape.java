package fr.trimatch.backend.model;

public abstract class Shape {
    protected String shapeName;
    protected String shapeColor;
    protected double x;
    protected double y;

    public Shape() {}

    public Shape (String shapeName, String shapeColor, double x, double y) {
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

    public String getShapePosition() {
        return x + " " + y;
    }


    public abstract double calculateShapeArea();
    public abstract double calculateShapePerimeter();
}
