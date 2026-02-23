package fr.trimatch.backend.model;

public class Shapes {
    protected String shapeName = "";
    protected String shapeColor = "";
    protected double area;
    protected double perimeter;

    protected double getShapeArea(){
        return area;
    }
    protected double getShapePerimeter(){
        return perimeter;
    }

    public String setShapeName(String shapeName) {
        this.shapeName = shapeName;
        return shapeName;
    }

    public String getShapeName() {
        return shapeName;
    }

    public String setShapeColor(String shapeColor) {
        this.shapeColor = shapeColor;
        return shapeColor;
    }

    public String getShapeColor() {
        return shapeColor;
    }
}
