package fr.trimatch.backend.model;

public class Triangle extends Shapes {
    private double triangleBase = 10;
    private double triangleHeight = 30;


    public double setTriangleBase(int triangleBase) {
        this.triangleBase = triangleBase;
        return triangleBase;
    }

    public double getTriangleBase() {
        return triangleBase;
    }

    public double setTriangleHeight(int triangleHeight) {
        this.triangleHeight = triangleHeight;
        return triangleHeight;
    }

    public double getTriangleHeight() {
        return triangleHeight;
    }

    @Override
    public double getShapeArea() {
        double area = triangleHeight * triangleBase;
        return area;
    }
    
}
