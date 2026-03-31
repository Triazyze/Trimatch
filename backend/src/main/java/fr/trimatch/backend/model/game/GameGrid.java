package fr.trimatch.backend.model.game;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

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

    public Gem[][] getGems() {
        return gems;
    }

    public void placeGem(int gemId, int scoreValue, int row, int col, int skinId) {
        gems[row][col] = new Gem(gemId, scoreValue, row, col, skinId);
    }

    public void initializeGrid(List<Integer> skinIds) {
        Random random = new Random();
        int gemId = 0;
        if (skinIds.isEmpty()) {
            throw new IllegalArgumentException("Il doit y avoir au moins un skin de disponible.");
        }
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                int randomIndex = random.nextInt(skinIds.size());
                int randomSkinId = skinIds.get(randomIndex);
                placeGem(gemId++, 100, i, j, randomSkinId);
            }
        }
    }

    public List<GemPosition> findMatches() {
        Set<GemPosition> matches = new HashSet<>();

        for (int row = 0; row < rows; row++) {
            int count = 1;
            for (int col = 1; col < columns; col++) {
                Gem current = gems[row][col];
                Gem previous = gems[row][col - 1];
                if (current != null && previous != null && current.getSkinId() == previous.getSkinId()) {
                    count++;
                } else {
                    if (count >= 3) {
                        for (int k = col - count; k < col; k++) {
                            matches.add(new GemPosition(row, k));
                        }
                    }
                    count = 1;
                }
            }
            if (count >= 3) {
                for (int k = columns - count; k < columns; k++) {
                    matches.add(new GemPosition(row, k));
                }
            }
        }

        for (int col = 0; col < columns; col++) {
            int count = 1;
            for (int row = 1; row < rows; row++) {
                Gem current = gems[row][col];
                Gem previous = gems[row - 1][col];
                if (current != null && previous != null && current.getSkinId() == previous.getSkinId()) {
                    count++;
                } else {
                    if (count >= 3) {
                        for (int k = row - count; k < row; k++) {
                            matches.add(new GemPosition(k, col));
                        }
                    }
                    count = 1;
                }
            }
            if (count >= 3) {
                for (int k = rows - count; k < rows; k++) {
                    matches.add(new GemPosition(k, col));
                }
            }
        }

        return new ArrayList<>(matches);
    }

    public void removeMatches() {
        List<GemPosition> matchingGems = findMatches();
        for (GemPosition pos : matchingGems) {
            gems[pos.row()][pos.column()] = null;
        }
    }

    public void refillGrid() {
    }

    public void swapGem(int row1, int col1, int row2, int col2) {
    }

    public void shuffleGrid() {
    }

}
