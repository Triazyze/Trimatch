package fr.trimatch.backend.service;

import fr.trimatch.backend.model.Circle;
import fr.trimatch.backend.model.Rectangle;
import fr.trimatch.backend.model.Triangle;
import fr.trimatch.backend.model.Shape;

public class TestFormes {
    public static void main(String[] args) {

        // Cercle
        Shape c = new Circle("Rond", "Rouge", 0, 0, 6);
        System.out.println("Je suis un " + c.getShapeName() + " et je suis " + c.getShapeColor());
        // Cast, pour indiquer à Java que si la "Shape c" est un "Cercle c1", alors applique le code.
        if (c instanceof Circle c1) {
            System.out.println("Le rayon du cercle est de: " + c1.getCircleRadius());
        }
        System.out.println("L'aire du cercle est de: " + c.calculateShapeArea());

        // Rectangle
        System.out.println("--------------------------------------------");
        Rectangle r = new Rectangle();
        r.setShapeName("Rectangle");
        r.setShapeColor("Vert");
        System.out.println("Je suis un " + r.getShapeName() + " et je suis " + r.getShapeColor());
        r.setRectangleLength(5.5);
        r.setRectangleWidth(8.9);
        System.out.println("La base du rectangle est de: " + r.getRectangleLength() + " et sa hauteur est de: "
                + r.getRectangleWidth());
        System.out.println("L'aire du rectangle est de: " + r.calculateShapeArea());

        // Triangle
        System.out.println("--------------------------------------------");
        Triangle t = new Triangle();
        t.setShapeName("Triangle");
        t.setShapeColor("Bleu");
        System.out.println("Je suis un " + t.getShapeName() + " et je suis " + t.getShapeColor());
        t.setTriangleSide(3);
        System.out.println("Le triangle a des coté de: " + t.getTriangleSide());
        System.out.println("L'aire du triangle est de: " + t.calculateShapeArea());
    }
}
