package fr.trimatch.backend.model;

public class Triangle extends Shape {
    private double triangleSide;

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
