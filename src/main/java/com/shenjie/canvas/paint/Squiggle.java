package com.shenjie.canvas.paint;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

import java.util.ArrayList;

public class Squiggle extends Shape implements DrawingShapeInterface {

    private Color colour = Color.BLACK;
    private ArrayList<Point> points = new ArrayList<Point>();
    private int lineThickness;

    public Squiggle(Point startingPoint, int lineThickness) {
        this.lineThickness = lineThickness;
    }

    public Squiggle(Point startingPoint) {
        this(startingPoint, 1);
    }

    public void setColor(Color color) {
        colour = color;
    }

    public void addPoint(Point point) {
        points.add(point);
    }

    public void setLineThickness(int lineThickness) {
        this.lineThickness = lineThickness;
    }

    @Override
    public void setThickness(int thickness) {
        this.lineThickness = thickness;
    }

    public void draw(GraphicsContext g) {
        g.setStroke(colour);
        g.setLineWidth(this.lineThickness);
        for (int i = 0; i < points.size() - 1; i++) {
            Point p1 = points.get(i);
            Point p2 = points.get(i + 1);
            g.strokeLine(p1.x, p1.y, p2.x, p2.y);
        }
    }

    public void drawOutline(GraphicsContext g) {
        draw(g);
    }

    public void mousePressed(double x, double y) {
        System.out.println("Started Squiggle");
        points.clear();
        points.add(new Point(x, y));
    }

    public void mouseDragged(double x, double y) {
        points.add(new Point(x, y));
    }

    public void mouseReleased(double x, double y) {
        System.out.println("Added Squiggle");
        points.add(new Point(x, y));
    }

    public String toString() {
        StringBuilder builder = new StringBuilder("Squiggle");
        for (Point point : points) {
            builder.append(",").append(point.x).append(",").append(point.y);
        }
        builder.append(",").append(colour).append(",").append(this.lineThickness);
        return builder.toString();
    }
}
