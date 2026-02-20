package fr.trimatch.backend;

import fr.trimatch.backend.model.Rond;
import fr.trimatch.backend.model.Rectangle;
import fr.trimatch.backend.model.Triangle;

public class TestFormes {
    public static void main(String[] args) {
        Rond rond = new Rond();
        System.out.println(rond.getRayon());
        Rectangle rectangle = new Rectangle();
        System.out.println(rectangle.getlongueur());
        Triangle triangle = new Triangle();
        System.out.println(triangle.getBase());
        System.out.println(triangle.getHauteur());
    }
}
