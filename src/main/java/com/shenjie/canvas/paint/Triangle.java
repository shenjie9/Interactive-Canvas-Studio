package com.shenjie.canvas.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Triangle extends Shape implements DrawingShapeInterface {
    private Point startingPoint;  // Initial point where the mouse was pressed
    private double width;
    private double height;
    private PaintPanel.FillStyle fillStyle;
    private Color colour = Color.BLACK;
    private int lineThickness;

    public Triangle(Point startingPoint, double width, double height, PaintPanel.FillStyle fillStyle, int lineThickness) {
        this.startingPoint = startingPoint;
        this.width = width;
        this.height = height;
        this.fillStyle = fillStyle;
        this.lineThickness = lineThickness;
    }

    public void setColor(Color color) {
        colour = color;
    }

    public String toString() {
        return "Triangle," + startingPoint.toString() + "," + width + "," + height + "," + colour + "," + this.fillStyle + "," + this.lineThickness;
    }
    public void setFillStyle(PaintPanel.FillStyle fillStyle) {
        this.fillStyle = fillStyle;
    }

    public void setLineThickness(int lineThickness) {
        this.lineThickness = lineThickness;
    }

    public void draw(GraphicsContext g) {
        g.setFill(this.colour);
        g.setLineWidth(this.lineThickness);

        double topLeftX = Math.min(startingPoint.x, startingPoint.x + width);
        double topLeftY = Math.min(startingPoint.y, startingPoint.y + height);

        double[] xPoints = {topLeftX, topLeftX + Math.abs(width), topLeftX + (Math.abs(width) / 2)};
        double[] yPoints;
        if (height >= 0) {
            // Triangle pointing downwards
            yPoints = new double[]{topLeftY, topLeftY, topLeftY + Math.abs(height)};
        } else {
            // Triangle pointing upwards
            yPoints = new double[]{topLeftY + Math.abs(height), topLeftY + Math.abs(height), topLeftY};
        }
        if (this.fillStyle == PaintPanel.FillStyle.SOLID) {
            g.setFill(this.colour);
            g.fillPolygon(xPoints, yPoints, 3);
        } else if (this.fillStyle == PaintPanel.FillStyle.OUTLINE) {
            g.setStroke(this.colour);
            g.strokePolygon(xPoints, yPoints, 3);
        }
    }

    public void drawOutline(GraphicsContext g) {
        g.setStroke(this.colour);
        g.setLineWidth(this.lineThickness);

        double topLeftX = Math.min(startingPoint.x, startingPoint.x + width);
        double topLeftY = Math.min(startingPoint.y, startingPoint.y + height);

        double[] xPoints = {topLeftX, topLeftX + Math.abs(width), topLeftX + (Math.abs(width) / 2)};
        double[] yPoints;
        if (height >= 0) {
            yPoints = new double[]{topLeftY, topLeftY, topLeftY + Math.abs(height)};
        } else {
            yPoints = new double[]{topLeftY + Math.abs(height), topLeftY + Math.abs(height), topLeftY};
        }

        g.strokePolygon(xPoints, yPoints, 3);
    }

    public void mousePressed(double x, double y) {
        System.out.println("Started Triangle");
        this.startingPoint = new Point(x, y);
        this.width = 0;
        this.height = 0;
    }

    public void mouseDragged(double x, double y) {
        this.width = x - startingPoint.x;
        this.height = y - startingPoint.y;
    }

    public void mouseReleased(double x, double y) {
        System.out.println("Finished Triangle");
        this.width = x - this.startingPoint.x;
        this.height = y - this.startingPoint.y;
    }
}
