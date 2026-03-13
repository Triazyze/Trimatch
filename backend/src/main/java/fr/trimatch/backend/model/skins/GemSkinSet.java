package fr.trimatch.backend.model.skins;

import java.util.List;
import java.util.ArrayList;

public class GemSkinSet {
    private int id;
    private String name;
    private List<GemSkin> gemSkins = new ArrayList<>();

    public GemSkinSet() {
    }

    // Set de gemmes sans gemmes
    public GemSkinSet(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Set de gemmes avec gemmes
    public GemSkinSet(int id, String name, List<GemSkin> gemSkins) {
        this.id = id;
        this.name = name;
        this.gemSkins = gemSkins;
    }

    public void addGemLook(GemSkin skin) {
        this.gemSkins.add(skin);
    }

    public long getId() {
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

    public List<GemSkin> getGemLooks() {
        return gemSkins;
    }

    public void setGemSkin(List<GemSkin> gemSkins) {
        this.gemSkins = gemSkins;
    }

    public int getGemSkinsAmount() {
        return gemSkins.size();
    }

}
