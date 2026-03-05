package fr.trimatch.backend.service;

import fr.trimatch.backend.model.GemLook;
import fr.trimatch.backend.model.BasicShapes.Circle;
import fr.trimatch.backend.model.BasicShapes.Rectangle;
import fr.trimatch.backend.model.BasicShapes.Shape;
import fr.trimatch.backend.model.BasicShapes.Triangle;

public class GemCreation {
    public static void main(String[] args) {

        // Declaration des formes
        Shape c = new Circle("Rond", "Rouge", 0, 0, 6);
        Shape r = new Rectangle("Rectangle", "Vert", 0, 0, 10, 5);
        Shape t = new Triangle("Triangle", "Bleu", 0, 0, 8);

        // Cercle
        System.out.println("Je suis un " + c.getShapeName() + " et je suis " + c.getShapeColor());
        // Cast, pour indiquer à Java que si la "Shape c" est un "Cercle c1", alors
        // applique le code.
        if (c instanceof Circle c1) {
            System.out.println("Le rayon du cercle est de: " + c1.getCircleRadius());
        }
        System.out.println("L'aire du cercle est de: " + c.calculateShapeArea());

        // Rectangle
        System.out.println("--------------------------------------------");
        r.setShapeName("Rectangle");
        r.setShapeColor("Vert");
        System.out.println("Je suis un " + r.getShapeName() + " et je suis " + r.getShapeColor());
        if (r instanceof Rectangle r1) {
            r1.setRectangleLength(5.5);
            r1.setRectangleWidth(8.9);
            System.out.println("La base du rectangle est de: " + r1.getRectangleLength() + " et sa hauteur est de: "
                    + r1.getRectangleWidth());
        }
        System.out.println("L'aire du rectangle est de: " + r.calculateShapeArea());

        // Triangle
        System.out.println("--------------------------------------------");
        t.setShapeName("Triangle");
        t.setShapeColor("Bleu");
        System.out.println("Je suis un " + t.getShapeName() + " et je suis " + t.getShapeColor());
        if (t instanceof Triangle t1) {
            t1.setTriangleSide(3);
            System.out.println("Le triangle a des coté de: " + t1.getTriangleSide());
        }
        System.out.println("L'aire du triangle est de: " + t.calculateShapeArea());

        // Ajout des formes
        System.out.println("--------------------------------------------");
        GemLook rubis = new GemLook();
        for (int i = 0; i < 1; i++) {
            rubis.addShape(c);
            rubis.addShape(r);
            rubis.addShape(t);
        }
        System.out.println("Ma gemme contient " + rubis.getShapesAmount() + " formes, qui sont: " + rubis.getShapes());
        System.out.println("L'aire totale est de: " + rubis.calculateTotalArea());
        System.out.println("Le perimètre total est de: " + rubis.calculateTotalPerimeter());

    }
}
