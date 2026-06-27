package com.shenjie.canvas.paint;

import java.util.ArrayList;
import java.util.Observable;

public class PaintModel extends Observable {
    private final ArrayList<Shape> shapes = new ArrayList<>();

    public void addShape(Shape shape) {
        this.shapes.add(shape);
        this.setChanged();
        this.notifyObservers();
    }

    public void clearShapes() {
        this.shapes.clear();
        this.setChanged();
        this.notifyObservers();
    }

    public ArrayList<Shape> getShapes() {
        return this.shapes;
    }

    public Shape deleteLastShape() {
        if (shapes.isEmpty()) {
            return null;
        }

        Shape item = shapes.remove(shapes.size() - 1);
        this.setChanged();
        this.notifyObservers();
        return item;
    }
}