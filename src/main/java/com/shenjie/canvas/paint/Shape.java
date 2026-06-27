package com.shenjie.canvas.paint;


import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Shape {
    protected int lineThickness = 1;

    public Shape(){
    }

    public void setThickness(int thickness) {
        this.lineThickness = thickness;
    }

    public void draw(GraphicsContext g) {

    }
    public void drawOutline(GraphicsContext g) {

    }

    public void mousePressed(double x, double y) {

    }

    public void mouseDragged(double x, double y) {

    }

    public void mouseReleased(double x, double y) {

    }
    public void setColor(Color color) {

    }

    public String toString() {
        return "";
    }

}
