package fr.trimatch.backend.model;

import fr.trimatch.backend.model.Rond;
import fr.trimatch.backend.model.Rectangle;
import fr.trimatch.backend.model.Triangle;

public class Formes {
    private int myNumber = 0;

    public int getNumber() {
        return myNumber;
    }

    public Formes() {
        this.myNumber = 0;
    }

    public Formes(int add) {
        this.myNumber += myNumber + add;
    }
}
