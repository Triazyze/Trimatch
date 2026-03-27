package fr.trimatch.backend.model.game;

public class Gem {
    private int id;
    private int scoreValue;
    private int row;
    private int column;
    private int skinId;

    public Gem(int id, int scoreValue, int row, int column, int skinId) {
        setId(id);
        setScoreValue(scoreValue);
        setPosition(row, column);
        setSkin(skinId);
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

    public int getSkinId() {
        return skinId;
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

    public void setSkin(int skinId) {
        if (skinId < 0) {
            throw new IllegalArgumentException("La gemme doit avoir un skin.");
        }
        this.skinId = skinId;
    }

}
