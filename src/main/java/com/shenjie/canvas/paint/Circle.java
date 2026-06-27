package com.shenjie.canvas.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Circle extends Shape implements DrawingShapeInterface {
        private Point centre;
        private double radius;
        private Point startingPoint;
        private Color colour = Color.BLACK;
        private PaintPanel.FillStyle fillStyle;
        private int lineThickness;

        public Circle(Point startingPoint, PaintPanel.FillStyle fillStyle, int lineThickness) {
                this.centre = startingPoint;
                this.radius = 0;
                this.startingPoint = startingPoint;
                this.fillStyle = fillStyle;
                this.lineThickness = lineThickness;
        }
        public void setRadius(double radius) {
                this.radius = radius;
        }

        public void setFillStyle(PaintPanel.FillStyle fillStyle) {
            this.fillStyle = fillStyle;
        }

        public void setLineThickness(int lineThickness) {
            this.lineThickness = lineThickness;
        }

        public String toString() {
                return "Circle," + this.centre.toString() + "," + this.radius + "," + colour+ "," + this.fillStyle + "," + this.lineThickness;
        }

        public void setColor(Color color) {
                colour = color;
        }

        public void draw(GraphicsContext g) {
            g.setStroke(this.colour);
            g.setLineWidth(lineThickness);
            double x = centre.x - radius;
            double y = centre.y - radius;

            if (this.fillStyle == PaintPanel.FillStyle.SOLID) {
                    g.setFill(this.colour);
                    g.fillOval(x, y, radius * 2, radius * 2);
            } else if (this.fillStyle == PaintPanel.FillStyle.OUTLINE) {
                    g.strokeOval(x, y, radius * 2, radius * 2);
            }

        }

        public void drawOutline(GraphicsContext g) {
            g.setStroke(this.colour);
            g.setLineWidth(lineThickness);
            double x = centre.x - radius;
            double y = centre.y - radius;
            g.strokeOval(x, y, radius * 2, radius * 2);
        }

        public void mousePressed(double x, double y) {
                System.out.println("Started Circle");
                this.startingPoint = new Point(x, y);
                this.centre = new Point(x, y);
                this.radius = 0;
        }

        public void mouseDragged(double x, double y) {
                this.radius = calculateRadius(x, y);
        }

        public void mouseReleased(double x, double y) {
                System.out.println("Added Circle");
                this.radius = calculateRadius(x, y);
        }

        private double calculateRadius(double x, double y) {
                return Math.hypot(x - startingPoint.x, y - startingPoint.y);
        }

}


