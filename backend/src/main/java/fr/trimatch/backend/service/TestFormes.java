package fr.trimatch.backend.service;

import fr.trimatch.backend.model.Circle;
import fr.trimatch.backend.model.Rectangle;
import fr.trimatch.backend.model.Triangle;

public class TestFormes {
    public static void main(String[] args) {

        // Cercle
        Circle c = new Circle();
        c.setShapeName("Rond");
        c.setShapeColor("Rouge");
        System.out.println("Je suis un " + c.getShapeName() + " et je suis " + c.getShapeColor());
        c.setCircleRadius(6);
        System.out.println("Le rayon du cercle est de: " + c.getCircleRadius());
        System.out.println("L'aire du cercle est de: " + c.getShapeArea());

        // Rectangle
        Rectangle r = new Rectangle();
        r.setShapeName("Rectangle");
        r.setShapeColor("Vert");
        System.out.println("Je suis un " + r.getShapeName() + " et je suis " + r.getShapeColor());
        r.setRectangleLength(5.5);
        r.setRectangleWidth(8.9);
        System.out.println("La base du rectangle est de: " + r.getRectangleLength() + " et sa hauteur est de: " + r.getRectangleWidth());
        System.out.println("L'aire du rectangle est de: " + r.getShapeArea());

        // Triangle
        Triangle t = new Triangle();
        t.setShapeName("Triangle");
        t.setShapeColor("Bleu");
        System.out.println("Je suis un " + t.getShapeName() + " et je suis " + t.getShapeColor());
        t.setTriangleBase(3);
        t.setTriangleHeight(10);
        System.out.println("La base du triangle est de: " + t.getTriangleBase() + " et sa hauteur est de: " + t.getTriangleHeight());
        System.out.println("L'aire du triangle est de: " + t.getShapeArea());
    }
}
