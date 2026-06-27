package com.shenjie.canvas.paint;


import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Oval extends Shape implements DrawingShapeInterface {
    private Point corner1;
    public Point corner2;
    private Point startingPoint;
    private PaintPanel.FillStyle fillStyle;
    private Color colour = Color.BLACK;
    private int lineThickness;

    public Oval(Point corner1, PaintPanel.FillStyle fillStyle, int lineThickness){
        this.corner1 = corner1;
        this.corner2 = new Point(corner1.x, corner1.y);
        this.startingPoint = corner1;
        this.fillStyle = fillStyle;
        this.lineThickness = lineThickness;
    }

    public void setCorner2(Point corner2) {
        this.corner2 = corner2;
    }

    public Point getCorner1() {
        return this.corner1;
    }

    public void setColor(Color color) {
        colour = color;
    }

    public Point getCorner2() {
        return this.corner2;}

    public void setFillStyle(PaintPanel.FillStyle fillStyle) {
        this.fillStyle = fillStyle;
    }

    public void setLineThickness(int lineThickness) {
        this.lineThickness = lineThickness;
    }

    @Override
    public String toString() {
        return "Oval," + this.corner1.toString() + "," + this.corner2.toString() + "," + colour + "," + this.fillStyle + "," + this.lineThickness;
    }

    public void draw(GraphicsContext g) {
        g.setStroke(this.colour);
        g.setFill(this.colour);
        g.setLineWidth(this.lineThickness);
        double x = this.getCorner1().x;
        double y = this.getCorner1().y;
        double width = Math.abs(this.getCorner2().x - x);
        double height = Math.abs(this.getCorner2().y - y);

        if (this.fillStyle == PaintPanel.FillStyle.SOLID) {
            g.fillOval(x, y, width, height);  // Fill the oval
        } else if (this.fillStyle == PaintPanel.FillStyle.OUTLINE) {
            g.strokeOval(x, y, width, height);  // Draw the outline of the oval
        }
    }

    public void drawOutline(GraphicsContext g) {
        g.setStroke(this.colour);
        g.setLineWidth(this.lineThickness);
        double x = this.getCorner1().x;
        double y = this.getCorner1().y;
        double width = Math.abs(this.corner2.x - x);
        double height = Math.abs(this.corner2.y - y);
        g.strokeOval(x, y, width, height);
    }

    public void mousePressed(double x, double y) {
        System.out.println("Started Oval");
        this.startingPoint = new Point(x, y);
        Point corner1 = new Point(x, y);
        this.corner1 = corner1;
    };

    public void mouseDragged(double x, double y) {
        this.corner1 = new Point(Math.min(startingPoint.x, x), Math.min(startingPoint.y, y));
        this.corner2 = new Point(Math.max(startingPoint.x, x), Math.max(startingPoint.y, y));
    }

    public void mouseReleased(double x, double y) {
        this.corner1 = new Point(Math.min(startingPoint.x, x), Math.min(startingPoint.y, y));
        this.corner2 = new Point(Math.max(startingPoint.x, x), Math.max(startingPoint.y, y));
    }}
