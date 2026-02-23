package fr.trimatch.backend.model;

public class Rond {
    private String rondTexte = "Rond instancié";
    private int rondRayon = 15;

    public String getRond() {
        return rondTexte;
    }

    public int setRondRayon(int rondRayon) {
        this.rondRayon = rondRayon;
        return rondRayon;
    }
    
    public int getRondRayon() {
        return rondRayon;
    }

}
