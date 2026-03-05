package fr.trimatch.backend.model;

import java.util.List;

import fr.trimatch.backend.model.BasicShapes.Shape;

import java.util.ArrayList;

public class GemLook {
    private long id;
    private List<Shape> shapes = new ArrayList<>();

    public GemLook() {
    }

    public GemLook(long id) {
        this.id = id;
    }

    public GemLook(long id, List<Shape> shapes) {
        this.id = id;
        this.shapes = shapes;
    }

    // On ajoute la forme "s" à la liste de formes "shapes"
    public void addShape(Shape s) {
        if (s.getShapePositionX() < 0 || s.getShapePositionY() < 0) {
            throw new IllegalArgumentException("Les coordonnées de la forme doivent etre supérieur ou égal à 0");
        } else if (s.calculateShapeArea() <= 0 || s.calculateShapePerimeter() <= 0) {
            throw new IllegalArgumentException("Les paramètres de la forme doivent etre supérieur à 0");
        } else {
            this.shapes.add(s);
        }
    }

    public List<Shape> getShapes() {
        return shapes;
    }

    public void setShapes(List<Shape> shapes) {
        this.shapes = shapes;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public int getShapesAmount() {
        return shapes.size();
    }

    // On parcours la liste des fomes "shapes" et on ajoute l'aire de chaque forme
    // "shape" de la liste
    public double calculateTotalArea() {
        double totalArea = 0;
        for (Shape shape : shapes) {
            totalArea += shape.calculateShapeArea();
        }
        return totalArea;
    }

    public double calculateTotalPerimeter() {
        double totalPerimeter = 0;
        for (Shape shape : shapes) {
            totalPerimeter += shape.calculateShapePerimeter();
        }
        return totalPerimeter;
    }

}
