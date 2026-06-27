package com.shenjie.canvas.paint;

import javafx.scene.paint.Color;

public class ShapeFactory {

    public static Shape createShape(String mode, Point startPoint, PaintPanel.FillStyle fillStyle, int thickness) {
        return switch (mode) {
            case "⬯" -> new Oval(startPoint, fillStyle, thickness);
            case "□" -> new Square(startPoint, 0, fillStyle, thickness);
            case "○" -> new Circle(startPoint, fillStyle, thickness);
            case "▭" -> new Rectangle(startPoint, 0, 0, fillStyle, thickness);
            case "△" -> new Triangle(startPoint, 0, 0, fillStyle, thickness);
            case "〰" -> new Wave(startPoint, fillStyle, thickness);
            case "ᕒ" -> new Polyline(startPoint, fillStyle, thickness);
            case "✎" -> new Squiggle(startPoint, thickness);
            default -> null;
        };
    }
}