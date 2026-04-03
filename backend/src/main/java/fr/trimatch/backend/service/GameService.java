package fr.trimatch.backend.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import fr.trimatch.backend.dto.gameDto.GameGemDTO;
import fr.trimatch.backend.dto.gameDto.GameGridDTO;
import fr.trimatch.backend.dto.gameDto.GameSwapRequestDTO;
import fr.trimatch.backend.model.game.GameGrid;
import fr.trimatch.backend.model.game.Gem;
import fr.trimatch.backend.model.skins.GemSkin;
import fr.trimatch.backend.model.skins.GemSkinSet;
import fr.trimatch.backend.repository.GemSkinSetRepository;
import fr.trimatch.backend.repository.GameRepository;

@Service
public class GameService {
    private final GameRepository gameRepository;
    private final GemSkinSetRepository gemSkinSetRepository;

    public GameService(GameRepository gameRepository, GemSkinSetRepository gemSkinSetRepository) {
        this.gameRepository = gameRepository;
        this.gemSkinSetRepository = gemSkinSetRepository;
    }

    public GameGridDTO getRandomGrid(int rows, int columns, int id, Long seedParam) {
        if (rows <= 0 || columns <= 0) {
            throw new IllegalArgumentException("La grille doit avoir des dimensions positives");
        }
        GemSkinSet gemSkinSet = gemSkinSetRepository.findByIdWithSkinsAndShapes(id)
                .orElseThrow(() -> new IndexOutOfBoundsException("Aucun skin de gemme avec l'id: " + id));

        Set<GemSkin> skinsSet = gemSkinSet.getGemSkins();
        if (skinsSet.isEmpty()) {
            throw new IllegalStateException("Aucune gemme disponible pour générer la grille");
        }
        List<Integer> skinIds = skinsSet.stream()
                .map(GemSkin::getId)
                .collect(Collectors.toList());

        long seed = (seedParam != null) ? seedParam : System.currentTimeMillis();
        GameGrid grid = new GameGrid(rows, columns, seed);
        int attempts = 0;
        grid.initializeGrid(skinIds);
        while (!grid.checkPossibleMatch() || !grid.validMatches().isEmpty()) {
            grid.shuffleGrid();
            attempts++;
            if (attempts >= 50) {
                seed = System.currentTimeMillis();
                grid = new GameGrid(rows, columns, seed);
                grid.initializeGrid(skinIds);
                attempts = 0;
            }
        }
        List<GameGemDTO> gems = new ArrayList<>(rows * columns);
        Gem[][] gridGems = grid.getGems();
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                Gem gem = gridGems[row][column];
                gems.add(new GameGemDTO(row, column, 100, gem.getSkinId()));
            }
        }
        return new GameGridDTO(rows, columns, seed, gems);
    }

    public GameGridDTO handleSwap(GameSwapRequestDTO requestSwap) {
        Long seed = requestSwap.grid().seed();
        GameGrid grid = (seed != null)
                ? new GameGrid(requestSwap.grid().rows(), requestSwap.grid().columns(), seed)
                : new GameGrid(requestSwap.grid().rows(), requestSwap.grid().columns());
        for (GameGemDTO gem : requestSwap.grid().gems()) {
            int row = gem.row();
            int column = gem.column();
            int skinId = gem.gemSkinId();
            grid.placeExistingGem(100, row, column, skinId);
        }
        int row1 = requestSwap.row1();
        int col1 = requestSwap.col1();
        int row2 = requestSwap.row2();
        int col2 = requestSwap.col2();

        if (grid.swapGemCheckIsValid(row1, col1, row2, col2)) {
            List<GameGemDTO> updatedGems = new ArrayList<>();
            Gem[][] gridGems = grid.getGems();

            for (int row = 0; row < requestSwap.grid().rows(); row++) {
                for (int col = 0; col < requestSwap.grid().columns(); col++) {
                    Gem gem = gridGems[row][col];
                    updatedGems.add(new GameGemDTO(row, col, 100, gem.getSkinId()));
                }
            }

            return new GameGridDTO(requestSwap.grid().rows(), requestSwap.grid().columns(), seed, updatedGems);
        } else {
            return requestSwap.grid();
        }
    }
}
