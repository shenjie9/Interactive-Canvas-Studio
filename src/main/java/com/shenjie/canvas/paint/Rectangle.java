package com.shenjie.canvas.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Rectangle extends Shape implements DrawingShapeInterface {
    private Point topLeft;
    private double width;
    private double height;
    private Point startingPoint;
    private PaintPanel.FillStyle fillStyle;
    private int lineThickness;
    private Color colour = Color.BLACK;

    public Rectangle(Point topLeft, double width, double height, PaintPanel.FillStyle fillStyle, int lineThickness) {
        this.topLeft = topLeft;
        this.width = width;
        this.height = height;
        this.fillStyle = fillStyle;
        this.lineThickness = lineThickness;
    }

    public String toString() {
        return "Rectangle," + topLeft.toString() + "," + width + "," + height + "," + colour + "," + this.fillStyle + "," + this.lineThickness;
    }
    public void setFillStyle(PaintPanel.FillStyle fillStyle) {
        this.fillStyle = fillStyle;
    }

    public void setLineThickness(int lineThickness) {
        this.lineThickness = lineThickness;
    }

    public void setColor(Color color) {
        colour = color;
    }

    public void draw(GraphicsContext g) {
        g.setLineWidth(this.lineThickness);
        if (this.fillStyle == PaintPanel.FillStyle.SOLID) {
            g.setFill(this.colour);
            g.fillRect(topLeft.x, topLeft.y, width, height);
        }else if (this.fillStyle == PaintPanel.FillStyle.OUTLINE) {
            g.setStroke(this.colour);
            g.strokeRect(topLeft.x, topLeft.y, width, height);
        }
    }

    public void drawOutline(GraphicsContext g) {
        g.setStroke(this.colour);
        g.setLineWidth(this.lineThickness);
        g.strokeRect(topLeft.x, topLeft.y, width, height);
    }

    public void mousePressed(double x, double y) {
        System.out.println("Started Rectangle");
        this.startingPoint = new Point(x, y);
        this.topLeft = new Point(x, y);
        this.width = 0;
        this.height = 0;
    }

    public void mouseDragged(double x, double y) {
        double changedWidth = Math.abs(x - startingPoint.x);
        double changedHeight = Math.abs(y - startingPoint.y);
        this.width = changedWidth;
        this.height = changedHeight;
        if (x < startingPoint.x || y < startingPoint.y) {
            if (x < startingPoint.x && y < startingPoint.y) {
                this.topLeft = new Point(startingPoint.x - changedWidth, startingPoint.y - changedHeight);

            } else if (x > startingPoint.x && y < startingPoint.y) {
                this.topLeft = new Point(startingPoint.x, startingPoint.y - changedHeight);
            } else if (x < startingPoint.x && y > startingPoint.y) {
                this.topLeft = new Point(startingPoint.x - changedWidth, startingPoint.y);
            }
        } else {
            this.topLeft = startingPoint;
        }
    }

    public void mouseReleased(double x, double y) {
        System.out.println("Added Rectangle");
        mouseDragged(x, y);
    }
}




