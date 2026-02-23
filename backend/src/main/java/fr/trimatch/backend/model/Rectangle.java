package fr.trimatch.backend.model;

public class Rectangle extends Shapes {
    private double rectangleLength;
    private double rectangleWidth;

    public double setRectangleLength(double rectangleLength) {
        this.rectangleLength = rectangleLength;
        return rectangleLength;
    }

    public double getRectangleLength() {
        return rectangleLength;
    }

    public double setRectangleWidth(double rectangleWidth) {
        this.rectangleWidth = rectangleWidth;
        return rectangleWidth;
    }

    public double getRectangleWidth() {
        return rectangleWidth;
    }

    @Override
    public double getShapeArea() {
        double area = rectangleLength * rectangleWidth;
        return area;
    }
}
