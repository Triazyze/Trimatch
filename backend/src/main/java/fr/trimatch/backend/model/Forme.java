package fr.trimatch.backend.model;

public class Forme {
    private int myNumber = 0;

    public int getNumber() {
        return myNumber;
    }

    public Forme() {
        this.myNumber = 0;
    }

    public Forme(int add) {
        this.myNumber += myNumber + add;
    }
}
