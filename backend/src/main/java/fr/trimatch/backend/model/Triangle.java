package fr.trimatch.backend.model;

public class Triangle {
    private String triangleTexte = "Triangle instancié";
    private int triangleBase = 10;
    private int triangleHauteur = 30;

    public String getTriangle() {
        return triangleTexte;
    }

    public int setTriangleBase(int triangleBase) {
        this.triangleBase = triangleBase;
        return triangleBase;
    }

    public int getTriangleBase() {
        return triangleBase;
    }

    public int setTriangleHauteur(int triangleHauteur) {
        this.triangleHauteur = triangleHauteur;
        return triangleHauteur;
    }

    public int getTriangleHauteur() {
        return triangleHauteur;
    }
    
}
