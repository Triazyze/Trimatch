package fr.trimatch.backend.dto;

import java.util.List;

public record GemSkinSetResponseDTO(
        Integer gemSkinSetId,
        String name,
        List<GemSkinResponseDTO> gemSkins) {
}
