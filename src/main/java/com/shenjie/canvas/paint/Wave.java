package com.shenjie.canvas.paint;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Wave extends Shape implements DrawingShapeInterface {
    private Point point1;
    private Point point2;
    private Color colour = Color.BLACK;
    private PaintPanel.FillStyle fillStyle;
    private int lineThickness;

    public Wave(Point point1, PaintPanel.FillStyle fillStyle, int lineThickness) {
        this.point1 = point1;
        this.fillStyle = fillStyle;
        this.lineThickness = lineThickness;
    }

    public void setPoint2(Point point2) {
        this.point2 = point2;
    }

    public Point getPoint1() {
        return point1;
    }

    public Point getPoint2() {
        return point2;
    }

    public void setFillStyle(PaintPanel.FillStyle fillStyle) {
        this.fillStyle = fillStyle;
    }

    public void setLineThickness(int lineThickness) {
        this.lineThickness = lineThickness;
    }

    public String toString() {
        return "Wave," + point1.toString() + "," + point2.toString() + "," + colour + "," + this.fillStyle + "," + this.lineThickness;
    }
    public void setColor(Color color) {
        this.colour = color;
    }

    public void draw(GraphicsContext g) {
        if (point1 == null || point2 == null) {
            return;
        }
        g.setStroke(this.colour);
        g.setLineWidth(this.lineThickness);
        double x1 = this.getPoint1().x;
        double y1 = this.getPoint1().y;
        double x2 = this.getPoint2().x;
        double y2 = this.getPoint2().y;

        // Use a series of close points mirroring the behaviour of the sin function to create a squiggle
        int numPoints = 300;
        // The frequency of the squiggle
        double wavelength = 40;
        // The height of the squiggle
        double amplitude = 8;
        double[] xPoints = new double[numPoints];
        double[] yPoints = new double[numPoints];

        // Calculate the direction unit direction vector components for each point of the squiggle. First
        // calculate the direction vector between the two points by subtracting the first point from the second point
        // then calculate the euclidean distance to get the magnitude. The unit direction vector is the direction
        // vector divided by the magnitude.

        double directionX = x2 - x1;
        double directionY = y2 - y1;
        double magnitude = Math.sqrt(directionX * directionX + directionY * directionY);
        if (magnitude == 0) {
            return;
        }

        // Calculate a vector in the direction of length one
        double unitDirectionX = directionX / magnitude;
        double unitDirectionY = directionY / magnitude;

        // Calculate the perpendicular direction vector components
        double normalX = -unitDirectionY;

        // Loop through the points to calculate the squiggle
        for (int i = 0; i < numPoints; i++) {
            // Calculate the parameter t, ranging from 0 to 1
            double t = (double) i / (numPoints - 1);

            // Calculate the base point along the line from point1 to point2
            double baseX = x1 + t * directionX;
            double baseY = y1 + t * directionY;

            // Calculate the sine wave offset along the perpendicular direction
            double offset = amplitude * Math.sin(t * 2 * Math.PI * (magnitude / wavelength));

            // Apply the offset to get the final squiggle point
            xPoints[i] = baseX + offset * normalX;
            yPoints[i] = baseY + offset * unitDirectionX;
        }

        // Draw the squiggle line by connecting each calculated point
        for (int i = 0; i < numPoints - 1; i++) {
            g.strokeLine(xPoints[i], yPoints[i], xPoints[i + 1], yPoints[i + 1]);
        }
    }

    public void drawOutline(GraphicsContext g) {
        if (point1 == null || point2 == null) {
            return;
        }
        g.setStroke(this.colour);
        g.setLineWidth(this.lineThickness);
        double x1 = this.getPoint1().x;
        double y1 = this.getPoint1().y;
        double x2 = this.getPoint2().x;
        double y2 = this.getPoint2().y;
        int numPoints = 300;
        double wavelength = 40;
        double amplitude = 8;
        double[] xPoints = new double[numPoints];
        double[] yPoints = new double[numPoints];
        double directionX = x2 - x1;
        double directionY = y2 - y1;
        double magnitude = Math.sqrt(directionX * directionX + directionY * directionY);
        if (magnitude == 0) {
            return;
        }
        double unitDirectionX = directionX / magnitude;
        double unitDirectionY = directionY / magnitude;
        double normalX = -unitDirectionY;
        for (int i = 0; i < numPoints; i++) {
            double t = (double) i / (numPoints - 1);
            double baseX = x1 + t * directionX;
            double baseY = y1 + t * directionY;

            double offset = amplitude * Math.sin(t * 2 * Math.PI * (magnitude / wavelength));
            xPoints[i] = baseX + offset * normalX;
            yPoints[i] = baseY + offset * unitDirectionX;
        }
        for (int i = 0; i < numPoints - 1; i++) {
            g.strokeLine(xPoints[i], yPoints[i], xPoints[i + 1], yPoints[i + 1]);
        }
    }

    public void mousePressed(double x, double y) {
        System.out.println("Started Squiggle");
        this.point1 = new Point(x, y);
    };

    public void mouseDragged(double x, double y) {
        this.point2 = new Point(x, y);

    }

    public void mouseReleased(double x, double y) {
        this.point2 = new Point(x, y);

    };
}
