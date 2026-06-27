package com.shenjie.canvas.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

import java.util.ArrayList;

public class Polyline extends Shape implements DrawingShapeInterface {
    private Point point1;
    private Point point2;
    private ArrayList<Point> points = new ArrayList<Point>();
    private PaintPanel.FillStyle fillStyle;
    private int lineThickness;
    private Color colour = Color.BLACK;

    public Polyline(Point point1, PaintPanel.FillStyle fillStyle, int lineThickness){
        this.point1 = point1;
        this.fillStyle = fillStyle;
        this.lineThickness = lineThickness;
    }

    @Override
    public String toString() {
        return "Polyline," + this.point1.toString() + "," + this.point2.toString() + "," + colour + "," + this.fillStyle + "," + this.lineThickness;
    }

    public void setFillStyle(PaintPanel.FillStyle fillStyle) {
        this.fillStyle = fillStyle;
    }

    public void setLineThickness(int lineThickness) {
        this.lineThickness = lineThickness;
    }

    public void addPoint(Point p) {
        points.add(p);
    }

    public void setColor(Color color) {
      colour = color;
    }

    public void draw(GraphicsContext g) {
        g.setStroke(this.colour);
        g.setLineWidth(this.lineThickness);
        if (points.size() >= 2) {
            for (int i = 0; i < points.size() - 1; i++) {
                Point p1 = points.get(i);
                Point p2 = points.get(i + 1);
                g.strokeLine(p1.x, p1.y, p2.x, p2.y);
            }
        }
    }

    public void drawOutline(GraphicsContext g) {
        g.setStroke(this.colour);
        g.setLineWidth(this.lineThickness);
        if (points.size() >= 2) {
            for (int i = 0; i < points.size() - 1; i++) {
                Point p1 = points.get(i);
                Point p2 = points.get(i + 1);
                g.strokeLine(p1.x, p1.y, p2.x, p2.y);
            }
        }
    }

    public void mousePressed(double x, double y) {
        System.out.println("Started Polyline");
        point1 = new Point(x, y);
        points.clear();
        points.add(point1);
    }

    public void mouseDragged(double x, double y) {
         // need implementation for visualizing the line as it is being drawn
    }

    public void mouseReleased(double x, double y) {
        point2 = new Point(x, y);
        points.add(point2); // Add the final point
    }

}
