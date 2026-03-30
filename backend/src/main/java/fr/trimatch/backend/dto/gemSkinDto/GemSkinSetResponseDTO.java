package fr.trimatch.backend.dto.gemSkinDto;

import java.util.List;

public record GemSkinSetResponseDTO(
        Integer gemSkinSetId,
        String name,
        List<GemSkinResponseDTO> gemSkins) {
}
