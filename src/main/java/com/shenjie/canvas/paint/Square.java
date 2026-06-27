package com.shenjie.canvas.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Square extends Shape implements DrawingShapeInterface {
    private Point topLeft;
    private double side;
    private Point startingPoint;
    private PaintPanel.FillStyle fillStyle;
    private int lineThickness;
    private Color colour = Color.BLACK;


    public Square(Point topLeft, double side, PaintPanel.FillStyle fillStyle, int lineThickness) {
        this.topLeft = topLeft;
        this.side = side;
        this.startingPoint = topLeft;
        this.fillStyle = fillStyle;
        this.lineThickness = lineThickness;
    }

    @Override
    public String toString() {
        return "Square," + topLeft.toString() + "," + side + "," + colour + "," + this.fillStyle + "," + this.lineThickness;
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
        g.setStroke(this.colour);
        g.setLineWidth(this.lineThickness);
        if (this.fillStyle == PaintPanel.FillStyle.SOLID) {
            g.setFill(this.colour);
            g.fillRect(topLeft.x, topLeft.y, side, side);
        } else if (this.fillStyle == PaintPanel.FillStyle.OUTLINE) {
            g.setStroke(this.colour);
            g.strokeRect(topLeft.x, topLeft.y, side, side);
        }
    }

    public void drawOutline(GraphicsContext g) {
        g.setStroke(this.colour);
        g.setStroke(Color.BLACK);
        g.setLineWidth(this.lineThickness);
        g.strokeRect(topLeft.x, topLeft.y, side, side);
    }

    public void mousePressed(double x, double y) {
        System.out.println("Started Square");
        this.topLeft = new Point(x, y);
        this.startingPoint = new Point(x, y);
        this.side = 0;
    }

    public void mouseDragged(double x, double y) {
        this.side = calculateSideLength(x, y);
        if (x < startingPoint.x || y < startingPoint.y) {
            if (x < startingPoint.x && y < startingPoint.y) {
                this.topLeft = new Point(startingPoint.x - this.side, startingPoint.y - this.side);
            } else if (x > startingPoint.x && y < startingPoint.y) {
                this.topLeft = new Point(startingPoint.x, startingPoint.y - this.side);
            } else if (x < startingPoint.x && y > startingPoint.y) {
                this.topLeft = new Point(startingPoint.x - this.side, startingPoint.y);
            }
        } else {
            this.topLeft = new Point(startingPoint.x, startingPoint.y);
        }
    }

    public void mouseReleased(double x, double y) {
        System.out.println("Added Square");
        mouseDragged(x, y);
    }

    private double calculateSideLength(double x, double y) {
        return Math.min(Math.abs(x - startingPoint.x), Math.abs(y - startingPoint.y));
    }
}

