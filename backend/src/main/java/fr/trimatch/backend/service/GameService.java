package fr.trimatch.backend.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;

import org.springframework.stereotype.Service;

import fr.trimatch.backend.dto.gameDto.GameGemResponseDTO;
import fr.trimatch.backend.dto.gameDto.GameGridResponseDTO;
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

    public GameGridResponseDTO getRandomGrid(int rows, int columns, int id) {
        if (rows <= 0 || columns <= 0) {
            throw new IllegalArgumentException("La grille doit avoir des dimensions positives");
        }
        GemSkinSet gemSkinSet = gemSkinSetRepository.findByIdWithSkinsAndShapes(id)
                .orElseThrow(() -> new IndexOutOfBoundsException("Aucun skin de gemme avec l'id: " + id));

        Set<GemSkin> skinsSet = gemSkinSet.getGemSkins();
        List<GemSkin> skins = new ArrayList<>(skinsSet); 

        if (skins.isEmpty()) {
            throw new IllegalStateException("Aucune gemme disponible pour générer la grille");
        }
        Random random = new Random();
        List<GameGemResponseDTO> gems = new ArrayList<>(rows * columns);
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                GemSkin skin = skins.get(random.nextInt(skins.size()));
                gems.add(new GameGemResponseDTO(row, column, skin.getId()));
            }
        }
        return new GameGridResponseDTO(rows, columns, gems);
    }
}
