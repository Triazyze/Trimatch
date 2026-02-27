package fr.trimatch.backend.service;

import fr.trimatch.backend.model.Circle;
import fr.trimatch.backend.model.Rectangle;
import fr.trimatch.backend.model.Triangle;
import fr.trimatch.backend.model.Shape;
import fr.trimatch.backend.model.GemLook;

public class TestComposition {
    public static void main(String[] args) {
        // Ajout des formes
        Shape c = new Circle("Rond", "Rouge", 0, 0, 6);
        Shape r = new Rectangle("Rectangle", "Vert", 0, 0, 10, 5);
        Shape t = new Triangle("Triangle", "Bleu", 0, 0, 8);

        // Rectangle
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
