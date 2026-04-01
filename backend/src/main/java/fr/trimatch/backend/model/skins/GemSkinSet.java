package fr.trimatch.backend.model.skins;

import java.util.List;
import java.util.Set;

import fr.trimatch.backend.dto.gemSkinDto.GemSkinResponseDTO;
import fr.trimatch.backend.dto.gemSkinDto.GemSkinSetResponseDTO;
import jakarta.persistence.*;

import java.util.HashSet;

@Entity
public class GemSkinSet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    @ManyToMany
    @JoinTable(name = "gem_skin_set_skins", joinColumns = @JoinColumn(name = "gem_skin_set_id"), inverseJoinColumns = @JoinColumn(name = "gem_skin_id"))
    private Set<GemSkin> gemSkins = new HashSet<>();

    public GemSkinSet() {
    }

    // Set de gemmes sans gemmes
    public GemSkinSet(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Set de gemmes avec gemmes
    public GemSkinSet(int id, String name, Set<GemSkin> gemSkins) {
        this.id = id;
        this.name = name;
        this.gemSkins = gemSkins;
    }

    public void addGemSkin(GemSkin skin) {
        if (!this.gemSkins.contains(skin)) {
            this.gemSkins.add(skin);
            skin.getGemSkinSets().add(this);
        }
    }

    public void removeGemSkin(GemSkin skin) {
        if (this.gemSkins.remove(skin)) {
            skin.getGemSkinSets().remove(this);
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<GemSkin> getGemSkins() {
        return gemSkins;
    }

    public void setGemSkin(Set<GemSkin> gemSkins) {
        this.gemSkins = gemSkins;
    }

    public int getGemSkinsAmount() {
        return gemSkins.size();
    }

    public GemSkinSetResponseDTO buildGemSkinSetResponseDTO() {
        List<GemSkinResponseDTO> gemSkinsDTO = this.getGemSkins()
                .stream()
                .map(GemSkin::buildGemSkinResponseDTO)
                .toList();
        GemSkinSetResponseDTO s = new GemSkinSetResponseDTO(
                this.getId(),
                this.getName(),
                gemSkinsDTO);
        return s;
    }

}
