package fr.trimatch.backend.model;

import java.util.List;
import java.util.ArrayList;

public class GemSet {
    private long id;
    private String name;
    private List<GemLook> gemLooks = new ArrayList<>();

    public GemSet() {
    }

    // Set de gemmes sans gemmes
    public GemSet(long id, String name) {
        this.id = id;
        this.name = name;
    }

    // Set de gemmes avec gemmes
    public GemSet(long id, String name, List<GemLook> gemLooks) {
        this.id = id;
        this.name = name;
        this.gemLooks = gemLooks;
    }

    public void addGemLook(GemLook gl) {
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

    public List<GemLook> getGemLooks() {
        return gemLooks;
    }

    public void setGemLooks(List<GemLook> gemLooks) {
        this.gemLooks = gemLooks;
    }

    public int getGemLooksAmount() {
        return gemLooks.size();
    }

}
