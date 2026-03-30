package fr.trimatch.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import fr.trimatch.backend.dto.gemSkinDto.GemSkinDetailResponseDTO;
import fr.trimatch.backend.dto.gemSkinDto.GemSkinSetCreateDTO;
import fr.trimatch.backend.dto.gemSkinDto.GemSkinSetResponseDTO;
import fr.trimatch.backend.model.skins.GemSkin;
import fr.trimatch.backend.model.skins.GemSkinSet;
import fr.trimatch.backend.repository.GemSkinRepository;
import fr.trimatch.backend.repository.GemSkinSetRepository;

@Service
public class GemSkinSetService {
    private final GemSkinSetRepository gemSkinSetRepository;
    private final GemSkinRepository gemSkinRepository;

    public GemSkinSetService(GemSkinSetRepository gemSkinSetRepository, GemSkinRepository gemSkinRepository) {
        this.gemSkinSetRepository = gemSkinSetRepository;
        this.gemSkinRepository = gemSkinRepository;
    }

    public List<GemSkinSetResponseDTO> getAll() {
        return gemSkinSetRepository.findAll()
                .stream()
                .map(GemSkinSet::buildGemSkinSetResponseDTO)
                .toList();
    }

    public GemSkinSet getById(int id) {
        return gemSkinSetRepository.findById(id)
                .orElseThrow(() -> new IndexOutOfBoundsException("Aucun set de gemmes avec l'id: " + id));
    }

    public GemSkinSetResponseDTO getSet(int id) {
        GemSkinSet set = getById(id);
        return set.buildGemSkinSetResponseDTO();
    }

    public GemSkinSetResponseDTO createSet(GemSkinSetCreateDTO gemSkinSetDTO) {
        if (gemSkinSetDTO == null || gemSkinSetDTO.name() == null || gemSkinSetDTO.name().isBlank()) {
            throw new IllegalArgumentException("Le nom du set de gemmes est requis.");
        }
        GemSkinSet set = new GemSkinSet();
        set.setName(gemSkinSetDTO.name());
        GemSkinSet saved = gemSkinSetRepository.save(set);
        return saved.buildGemSkinSetResponseDTO();
    }

    public GemSkinSetResponseDTO updateSet(int id, GemSkinSetCreateDTO gemSkinSetDTO) {
        if (gemSkinSetDTO == null || gemSkinSetDTO.name() == null || gemSkinSetDTO.name().isBlank()) {
            throw new IllegalArgumentException("Le nom du set de gemmes est requis.");
        }
        GemSkinSet set = gemSkinSetRepository.findById(id)
                .orElseThrow(() -> new IndexOutOfBoundsException("Aucun set de gemmes avec l'id: " + id));
        set.setName(gemSkinSetDTO.name());
        GemSkinSet saved = gemSkinSetRepository.save(set);
        return saved.buildGemSkinSetResponseDTO();
    }

    public void delete(int id) {
        if (!gemSkinSetRepository.existsById(id)) {
            throw new IndexOutOfBoundsException("Set de gemmes introuvable");
        }
        gemSkinSetRepository.deleteById(id);
    }

    public GemSkinSetResponseDTO addGemSkin(int setId, int gemSkinId) {
        GemSkinSet set = getById(setId);
        GemSkin skin = gemSkinRepository.findById(gemSkinId)
                .orElseThrow(() -> new IndexOutOfBoundsException("Aucun skin de gemme avec l'id: " + gemSkinId));
        set.addGemSkin(skin);
        GemSkinSet saved = gemSkinSetRepository.save(set);
        return saved.buildGemSkinSetResponseDTO();
    }

    public GemSkinSetResponseDTO removeGemSkin(int setId, int gemSkinId) {
        GemSkinSet set = getById(setId);
        GemSkin skin = gemSkinRepository.findById(gemSkinId)
                .orElseThrow(() -> new IndexOutOfBoundsException("Aucune gemme avec l'id: " + gemSkinId));
        set.removeGemSkin(skin);
        GemSkinSet saved = gemSkinSetRepository.save(set);
        return saved.buildGemSkinSetResponseDTO();
    }

    public List<GemSkinDetailResponseDTO> getGemSkins(int setId) {
        return getById(setId).getGemSkins()
                .stream()
                .map(GemSkin::buildGemSkinDetailResponseDTO)
                .toList();
    }

}
