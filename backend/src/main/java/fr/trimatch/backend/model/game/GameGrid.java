package fr.trimatch.backend.model.game;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class GameGrid {
    private final int rows;
    private final int columns;
    private final Gem[][] gems;
    private int nextGemId = 0;
    private final Random random;

    public GameGrid(int rows, int columns) {
        if (rows <= 0 || columns <= 0) {
            throw new IllegalArgumentException("La grille doit avoir des dimensions positives");
        }
        this.rows = rows;
        this.columns = columns;
        this.gems = new Gem[rows][columns];
        this.random = new Random();
    }

    public GameGrid(int rows, int columns, long seed) {
        if (rows <= 0 || columns <= 0) {
            throw new IllegalArgumentException("La grille doit avoir des dimensions positives");
        }
        this.rows = rows;
        this.columns = columns;
        this.gems = new Gem[rows][columns];
        this.random = new Random(seed);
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

    public void createRandomGem(int scoreValue, int row, int col, List<Integer> skinIds) {
        if (skinIds.isEmpty()) {
            throw new IllegalArgumentException("Il doit y avoir au moins un skin de disponible.");
        }
        nextGemId++;
        int randomIndex = random.nextInt(skinIds.size());
        int skinId = skinIds.get(randomIndex);
        gems[row][col] = new Gem(nextGemId, scoreValue, row, col, skinId);
    }

    public void placeExistingGem(int scoreValue, int row, int col, int skinId) {
        gems[row][col] = new Gem(nextGemId++, scoreValue, row, col, skinId);
    }

    public void initializeGrid(List<Integer> skinIds) {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                createRandomGem(100, i, j, skinIds);
            }
        }
    }

    public boolean checkPossibleMatch() {
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < columns; col++) {
                if (col + 1 < columns) {
                    swapGem(row, col, row, col + 1);
                    if (!validMatches().isEmpty()) {
                        swapGem(row, col, row, col + 1);
                        return true;
                    }
                    swapGem(row, col, row, col + 1);
                }
                if (row + 1 < rows) {
                    swapGem(row, col, row + 1, col);
                    if (!validMatches().isEmpty()) {
                        swapGem(row, col, row + 1, col);
                        return true;
                    }
                    swapGem(row, col, row + 1, col);
                }
            }
        }
        return false;
    }

    public List<GemPosition> validMatches() {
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
        List<GemPosition> matchingGems = validMatches();
        for (GemPosition pos : matchingGems) {
            gems[pos.row()][pos.column()] = null;
        }
    }

    public void refillGrid(List<Integer> skinIds) {
        for (int col = 0; col < columns; col++) {
            int writeRow = rows - 1;

            for (int row = rows - 1; row >= 0; row--) {
                Gem gem = gems[row][col];
                if (gem != null) {
                    gems[writeRow][col] = gem;
                    if (writeRow != row) {
                        gem.setPosition(writeRow, col);
                        gems[row][col] = null;
                    }
                    writeRow--;
                }
            }
            for (int row = writeRow; row >= 0; row--) {
                createRandomGem(100, row, col, skinIds);
            }
        }
    }

    public void swapGem(int row1, int col1, int row2, int col2) {
        if (row1 < 0 || row1 >= rows || col1 < 0 || col1 >= columns
                || row2 < 0 || row2 >= rows || col2 < 0 || col2 >= columns) {
            throw new IllegalArgumentException("Coordonnées hors de la grille.");
        }
        int rowDiff = Math.abs(row1 - row2);
        int colDiff = Math.abs(col1 - col2);
        if (rowDiff + colDiff != 1) {
            throw new IllegalArgumentException("Les gemmes doivent être adjacentes.");
        }
        Gem gemA = gems[row1][col1];
        Gem gemB = gems[row2][col2];
        if (gemA == null || gemB == null) {
            throw new IllegalArgumentException("Impossible d'échanger une case vide.");
        }
        gems[row1][col1] = gemB;
        gems[row2][col2] = gemA;
        gemA.setPosition(row2, col2);
        gemB.setPosition(row1, col1);
    }

    public boolean swapGemCheckIsValid(int row1, int col1, int row2, int col2) {
        swapGem(row1, col1, row2, col2);
        if (validMatches().isEmpty()) {
            swapGem(row1, col1, row2, col2);
            return false;
        }
        return true;
    }

    public void shuffleGrid() {
        List<Gem> list = new ArrayList<>(rows * columns);
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < columns; col++) {
                Gem gem = gems[row][col];
                if (gem == null) {
                    throw new IllegalStateException("Impossible de mélanger une grille avec des cases vides.");
                }
                list.add(gem);
            }
        }

        int attempts = 0;
        do {
            Collections.shuffle(list, random);
            int index = 0;
            for (int row = 0; row < rows; row++) {
                for (int col = 0; col < columns; col++) {
                    Gem gem = list.get(index++);
                    gems[row][col] = gem;
                    gem.setPosition(row, col);
                }
            }
            attempts++;
        } while (!checkPossibleMatch() && attempts < 50);
    }

}
