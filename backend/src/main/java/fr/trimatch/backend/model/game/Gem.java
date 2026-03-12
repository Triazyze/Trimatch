package fr.trimatch.backend.model.game;

import fr.trimatch.backend.model.skins.GemSkin;

public class Gem {
    private int id;
    private int scoreValue;
    private int row;
    private int column;
    private GemSkin skin;

    public Gem(int id, int scoreValue, int row, int column, GemSkin skin) {
        setId(id);
        setScoreValue(scoreValue);
        setPosition(row, column);
        setSkin(skin);
    }

    public Gem() {
    }

    public int getId() {
        return id;
    }

    public int getScoreValue() {
        return scoreValue;
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public GemPosition getPosition() {
        return new GemPosition(row, column);
    }

    public GemSkin getSkin() {
        return skin;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setScoreValue(int scoreValue) {
        if (scoreValue < 0) {
            throw new IllegalArgumentException("Le score doit être supérieur ou egal a 0.");
        }
        this.scoreValue = scoreValue;
    }

    public void setPosition(int row, int column){
        if (row < 0 || column < 0) {
            throw new IllegalArgumentException("La position doit être supérieure ou egale a 0.");
        }
        this.row = row;
        this.column = column;
    }

    public void setSkin(GemSkin skin) {
        if (skin == null) {
            throw new IllegalArgumentException("La gemme doit avoir un skin.");
        }
        this.skin = skin;
    }

}
