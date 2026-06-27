package com.shenjie.canvas.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public interface DrawingShapeInterface {
    void mousePressed(double x, double y);

    void mouseDragged(double x, double y);

    void mouseReleased(double x, double y);

    void draw(GraphicsContext g);

    void drawOutline(GraphicsContext g);
}
