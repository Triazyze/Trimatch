package fr.trimatch.backend.model;

public class Rectangle extends Shape {
    private double rectangleLength;
    private double rectangleWidth;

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
