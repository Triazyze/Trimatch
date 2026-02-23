package fr.trimatch.backend.service;

import fr.trimatch.backend.model.Rond;
import fr.trimatch.backend.model.Rectangle;
import fr.trimatch.backend.model.Triangle;

public class TestFormes {
    public static void main(String[] args) {
        Rond rond = new Rond();
        System.out.println(rond.getRond());
        System.out.println(rond.getRondRayon());
        rond.setRondRayon(33);
        System.out.println(rond.getRondRayon());
        Rectangle rectangle = new Rectangle();
        System.out.println(rectangle.getRectangle());
        Triangle triangle = new Triangle();
        System.out.println(triangle.getTriangle());
    }
}
