package com.shenjie.canvas.paint;

import javafx.event.EventHandler;
import javafx.event.EventType;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class PaintPanel extends Canvas implements EventHandler<MouseEvent> {
    private String mode = "○";
    private PaintModel model;
    private Shape drawingShape;

    private final ArrayList<Shape> undoShapes = new ArrayList<>();
    private final ArrayList<Shape> cutAndCopyShapes = new ArrayList<>();
    public FillStyle currentfillStyle = FillStyle.SOLID;
    public Thickness currentThickness = Thickness.ONE;
    private Color backgroundColor = Color.WHITE;
    private Color colour = Color.BLACK;

    public PaintPanel(PaintModel model) {
        super();
        this.model = model;
        this.drawingShape = ShapeFactory.createShape(this.mode, new Point(0, 0), currentfillStyle,
                currentThickness.getValue());

        this.addEventHandler(MouseEvent.MOUSE_PRESSED, this);
        this.addEventHandler(MouseEvent.MOUSE_RELEASED, this);
        this.addEventHandler(MouseEvent.MOUSE_MOVED, this);
        this.addEventHandler(MouseEvent.MOUSE_CLICKED, this);
        this.addEventHandler(MouseEvent.MOUSE_DRAGGED, this);
    }

    public enum FillStyle { SOLID, OUTLINE }

    public enum Thickness {ONE(1), TWO(2), THREE(3), FOUR(4), FIVE(5), SIX(6),
        SEVEN(7), EIGHT(8), NINE(9);
        private final int value;

        Thickness(int value) {
            this.value = value;
        }
        public int getValue() { return value; }
    }

    public void setMode(String mode) {
        this.mode = mode;
        System.out.println(this.mode);
        drawingShape = ShapeFactory.createShape(this.mode, new Point(0, 0), currentfillStyle,
                currentThickness.getValue());
    }

    public void setFileFeatures(String feature) {
        if (feature.matches("\\d+")) {
            setThickness(Integer.parseInt(feature));
        } else if (feature.equals("Solid")) {
            currentfillStyle = FillStyle.SOLID;
            setMode(this.mode);
        } else if (feature.equals("Outline")) {
            currentfillStyle = FillStyle.OUTLINE;
            setMode(this.mode);
        } else if (feature.equals("New")) {
            model.clearShapes();
            undoShapes.clear();
            cutAndCopyShapes.clear();
        } else if (feature.equals("Save")) {
            saveDrawingAs();
        } else if (feature.equals("Open")) {
            openDrawing();
        } else if (feature.equals("Undo")) {
            Shape lastShape = model.deleteLastShape();
            if (lastShape != null) {
                undoShapes.add(lastShape);
            }
        } else if (feature.equals("Redo")) {
            if (!undoShapes.isEmpty()) {
                model.addShape(undoShapes.remove(undoShapes.size() - 1));
            } else {
                System.out.println("Nothing to redo.");
            }
        } else if (feature.equals("Cut")) {
            Shape lastShape = model.deleteLastShape();
            if (lastShape != null) {
                cutAndCopyShapes.add(lastShape);
            }
        } else if (feature.equals("Copy")) {
            if (!model.getShapes().isEmpty()) {
                cutAndCopyShapes.add(model.getShapes().get(model.getShapes().size() - 1));
            }
        } else if (feature.equals("Paste")) {
            if (!cutAndCopyShapes.isEmpty()) {
                model.addShape(cutAndCopyShapes.get(cutAndCopyShapes.size() - 1));
            }
        } else if (feature.equals("Dark Mode")) {
            changeToDarkMode();
            return;
        } else if (feature.equals("Light Mode")) {
            changeToLightMode();
            return;
        }
        update();
    }

    private void setThickness(int thicknessValue) {
        for (Thickness thickness : Thickness.values()) {
            if (thickness.getValue() == thicknessValue) {
                currentThickness = thickness;
                break;
            }
        }
        setMode(this.mode);
    }

    @Override
    public void handle(MouseEvent mouseEvent) {
        if (drawingShape == null) return;
        EventType<MouseEvent> mouseEventType = (EventType<MouseEvent>) mouseEvent.getEventType();
        double x1 = mouseEvent.getX();
        double y1 = mouseEvent.getY();

        drawingShape.setColor(this.colour);
        if (mouseEventType.equals(MouseEvent.MOUSE_PRESSED)) {
            drawingShape.mousePressed(x1, y1);
        } else if (mouseEventType.equals(MouseEvent.MOUSE_DRAGGED)) {
            drawingShape.mouseDragged(x1, y1);
            update();
            undoShapes.clear();
        } else if (mouseEventType.equals(MouseEvent.MOUSE_RELEASED)) {
            drawingShape.mouseReleased(x1, y1);
            model.addShape(drawingShape);
            setMode(this.mode);
            update();
        }
    }

    public void update(int x) {
        if (x == 1) {
            this.update();
        }
    }

    private void saveDrawingAs() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save Drawing");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Canvas Drawing Files", "*.canvas")
        );
        fileChooser.setInitialFileName("drawing.canvas");

        File selectedFile = fileChooser.showSaveDialog(this.getScene().getWindow());

        if (selectedFile != null) {
            saveShapesToFile(model.getShapes(), selectedFile);
        }
    }

    private void openDrawing() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Open Drawing");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Canvas Drawing Files", "*.canvas")
        );

        File selectedFile = fileChooser.showOpenDialog(this.getScene().getWindow());

        if (selectedFile != null) {
            loadFile(selectedFile);
        }
    }

    public void saveShapesToFile(ArrayList<Shape> shapes, File file) {
        try {
            if (!file.exists()) {
                file.createNewFile();
            }
            try (PrintWriter writer = new PrintWriter(new FileWriter(file, false))) {
                for (Shape shape : shapes) {
                    writer.println(shape.toString());
                }
                System.out.println("Shapes saved successfully to: " + file.getAbsolutePath());
            }
        } catch (IOException e) {
            System.out.println("An error occurred while creating or writing to the file.");
            e.printStackTrace();
        }
    }

    public void loadFile(File file) {
        try {
            if (!file.exists()) {
                System.out.println("File does not exist.");
                return;
            }
            model.clearShapes();
            List<String> lines = java.nio.file.Files.readAllLines(file.toPath());
            for (String line : lines) {
                if (line.isBlank()) continue;
                String[] parts = line.split(",");
                String shapeType = parts[0];
                try {
                    switch (shapeType) {
                        case "Circle":
                            Circle circle = new Circle(new Point(Double.parseDouble(parts[1]), Double.parseDouble(parts[2])), currentfillStyle, currentThickness.getValue());
                            circle.setRadius(Double.parseDouble(parts[3]));
                            circle.setColor(Color.valueOf(parts[4]));
                            circle.setFillStyle(FillStyle.valueOf(parts[5]));
                            circle.setLineThickness(Integer.parseInt(parts[6]));
                            model.addShape(circle);
                            break;
                        case "Rectangle":
                            Rectangle rectangle = new Rectangle(new Point(Double.parseDouble(parts[1]), Double.parseDouble(parts[2])), Double.parseDouble(parts[3]), Double.parseDouble(parts[4]), currentfillStyle, currentThickness.getValue());
                            rectangle.setColor(Color.valueOf(parts[5]));
                            rectangle.setFillStyle(FillStyle.valueOf(parts[6]));
                            rectangle.setLineThickness(Integer.parseInt(parts[7]));
                            model.addShape(rectangle);
                            break;
                        case "Square":
                            Square square = new Square(new Point(Double.parseDouble(parts[1]), Double.parseDouble(parts[2])), Double.parseDouble(parts[3]), currentfillStyle, currentThickness.getValue());
                            square.setColor(Color.valueOf(parts[4]));
                            square.setFillStyle(FillStyle.valueOf(parts[5]));
                            square.setLineThickness(Integer.parseInt(parts[6]));
                            model.addShape(square);
                            break;
                        case "Wave":
                            Wave wave = new Wave(new Point(Double.parseDouble(parts[1]), Double.parseDouble(parts[2])), currentfillStyle, currentThickness.getValue());
                            wave.setPoint2(new Point(Double.parseDouble(parts[3]), Double.parseDouble(parts[4])));
                            wave.setColor(Color.valueOf(parts[5]));
                            wave.setFillStyle(FillStyle.valueOf(parts[6]));
                            wave.setLineThickness(Integer.parseInt(parts[7]));
                            model.addShape(wave);
                            break;
                        case "Squiggle":
                            loadSquiggle(parts);
                            break;
                        case "Oval":
                            Oval oval = new Oval(new Point(Double.parseDouble(parts[1]), Double.parseDouble(parts[2])), currentfillStyle, currentThickness.getValue());
                            oval.setCorner2(new Point(Double.parseDouble(parts[3]), Double.parseDouble(parts[4])));
                            oval.setColor(Color.valueOf(parts[5]));
                            oval.setFillStyle(FillStyle.valueOf(parts[6]));
                            oval.setLineThickness(Integer.parseInt(parts[7]));
                            model.addShape(oval);
                            break;
                        case "Triangle":
                            Triangle triangle = new Triangle(new Point(Double.parseDouble(parts[1]), Double.parseDouble(parts[2])), Double.parseDouble(parts[3]), Double.parseDouble(parts[4]), currentfillStyle, currentThickness.getValue());
                            triangle.setColor(Color.valueOf(parts[5]));
                            triangle.setFillStyle(FillStyle.valueOf(parts[6]));
                            triangle.setLineThickness(Integer.parseInt(parts[7]));
                            model.addShape(triangle);
                            break;
                        case "Polyline":
                            Polyline polyline = new Polyline(new Point(Double.parseDouble(parts[1]), Double.parseDouble(parts[2])), currentfillStyle, currentThickness.getValue());
                            polyline.addPoint(new Point(Double.parseDouble(parts[1]), Double.parseDouble(parts[2])));
                            polyline.addPoint(new Point(Double.parseDouble(parts[3]), Double.parseDouble(parts[4])));
                            polyline.setColor(Color.valueOf(parts[5]));
                            polyline.setLineThickness(Integer.parseInt(parts[6]));
                            model.addShape(polyline);
                            break;
                        default:
                            System.out.println("Invalid shape type: " + shapeType);
                    }
                } catch (RuntimeException parseError) {
                    System.out.println("Skipping malformed shape line: " + line);
                    parseError.printStackTrace();
                }
            }
            undoShapes.clear();
            update();
        } catch (IOException e) {
            System.out.println("An error occurred while reading the file.");
            e.printStackTrace();
        }
    }

    private void loadSquiggle(String[] parts) {
        if (parts.length < 6 || parts.length % 2 != 0) {
            throw new IllegalArgumentException("Malformed squiggle line");
        }
        Color savedColor = Color.valueOf(parts[parts.length - 2]);
        int savedThickness = Integer.parseInt(parts[parts.length - 1]);
        Squiggle squiggle = new Squiggle(new Point(0, 0), savedThickness);
        for (int i = 1; i < parts.length - 2; i += 2) {
            squiggle.addPoint(new Point(Double.parseDouble(parts[i]), Double.parseDouble(parts[i + 1])));
        }
        squiggle.setColor(savedColor);
        model.addShape(squiggle);
    }

    public void setColourChooserPanel(Color color) {
        this.colour = color;
    }

    public void paint() {
        update();
    }

    public void update() {
        GraphicsContext g2d = this.getGraphicsContext2D();
        g2d.clearRect(0, 0, this.getWidth(), this.getHeight());
        if (backgroundColor == Color.WHITE) {
            changeToLightMode();
        } else {
            changeToDarkMode();
        }
    }

    public void changeToDarkMode() {
        GraphicsContext g2d = this.getGraphicsContext2D();
        g2d.setFill(Color.BLACK);
        g2d.fillRect(0, 0, this.getWidth(), this.getHeight());
        drawAllShapes(g2d);
        backgroundColor = Color.BLACK;
    }

    public void changeToLightMode() {
        GraphicsContext g2d = this.getGraphicsContext2D();
        g2d.setFill(Color.WHITE);
        g2d.fillRect(0, 0, this.getWidth(), this.getHeight());
        drawAllShapes(g2d);
        backgroundColor = Color.WHITE;
    }

    private void drawAllShapes(GraphicsContext g2d) {
        for (Shape shape : model.getShapes()) {
            shape.draw(g2d);
        }
        if (drawingShape != null) {
            drawingShape.drawOutline(g2d);
        }
    }
}
