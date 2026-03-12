package fr.trimatch.backend.model.skins;

import java.util.List;
import java.util.ArrayList;

public class GemSkinSet {
    private long id;
    private String name;
    private List<GemSkin> gemLooks = new ArrayList<>();

    public GemSkinSet() {
    }

    // Set de gemmes sans gemmes
    public GemSkinSet(long id, String name) {
        this.id = id;
        this.name = name;
    }

    // Set de gemmes avec gemmes
    public GemSkinSet(long id, String name, List<GemSkin> gemLooks) {
        this.id = id;
        this.name = name;
        this.gemLooks = gemLooks;
    }

    public void addGemLook(GemSkin gl) {
        this.gemLooks.add(gl);
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<GemSkin> getGemLooks() {
        return gemLooks;
    }

    public void setGemLooks(List<GemSkin> gemLooks) {
        this.gemLooks = gemLooks;
    }

    public int getGemLooksAmount() {
        return gemLooks.size();
    }

}
