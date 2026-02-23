package fr.trimatch.backend.model;

public class Circle extends Shapes {
    private double circleRadius;

    public double setCircleRadius(double circleRadius) {
        this.circleRadius = circleRadius;
        return circleRadius;
    }

    public double getCircleRadius() {
        return circleRadius;
    }

    @Override
    public double getShapeArea() {
        double area = 3.14 * Math.pow(circleRadius, 2);
        return area;
    }

}
