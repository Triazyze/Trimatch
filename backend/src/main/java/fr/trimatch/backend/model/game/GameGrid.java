package fr.trimatch.backend.model.game;

public class GameGrid {
    private final int rows;
    private final int columns;
    private final Gem[][] gems;

    public GameGrid(int rows, int columns) {
        if (rows <= 0 || columns <= 0) {
            throw new IllegalArgumentException("La grille doit avoir des dimensions positives");
        }
        this.rows = rows;
        this.columns = columns;
        this.gems = new Gem[rows][columns];
    }

    public int getRows() {
        return rows;
    }

    public int getColumns() {
        return columns;
    }

    public Gem[][] getGems(){
        return gems;
    }

    public void initializeGrid() {
    }

    public void placeGem() {
    }

    public void refillGrid() {
    }

    public void swapGem(int row1, int col1, int row2, int col2) {
    }

    public void findMatches() {
    }

    public void removeMatches() {
    }

    public void shuffleGrid() {
    }

}
