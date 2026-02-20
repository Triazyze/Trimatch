package fr.trimatch.backend.service;
import fr.trimatch.backend.model.Forme;

public class Fonctions {

    public static Forme afficherNouvelleForme() {
        Forme f = new Forme();
        return f;
    }

    public static Forme afficherNouvelleFormeAdditionnelle(int addition) {
        Forme f = new Forme(addition);
        return f;
    }
    
}
