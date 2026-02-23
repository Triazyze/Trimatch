package fr.trimatch.backend.model;

public class Rectangle {
    private String rectangleTexte = "Rectangle instancié";
    private int rectangleLongueur = 10;
    private int rectangleLargeur = 20;

    public String getRectangle() {
        return rectangleTexte;
    }

    public int setRectangleLongueur(int rectangleLongueur) {
        this.rectangleLongueur = rectangleLongueur;
        return rectangleLongueur;
    }

    public int getRectangleLongueur() {
        return rectangleLongueur;
    }

    public int setRectangleLargeur(int rectangleLargeur) {
        this.rectangleLargeur = rectangleLargeur;
        return rectangleLargeur;
    }

    public int getRectangleLargeur() {
        return rectangleLargeur;
    }
}
