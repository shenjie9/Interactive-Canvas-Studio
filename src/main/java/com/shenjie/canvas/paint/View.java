package com.shenjie.canvas.paint;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.SeparatorMenuItem;
import javafx.scene.paint.Color;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class View {

    private PaintModel paintModel;
    private PaintPanel paintPanel;
    private ShapeChooserPanel shapeChooserPanel;
    private FileFeatures fileFeatures;
    private ColourChooserPanel colourChooserPanel;

    public View(PaintModel model, Stage stage) {
        this.paintModel = model;

        this.paintPanel = new PaintPanel(this.paintModel);
        this.shapeChooserPanel = new ShapeChooserPanel(this);
        this.fileFeatures = new FileFeatures(this);
        this.colourChooserPanel = new ColourChooserPanel(this);

        BorderPane root = new BorderPane();
        root.setTop(this.fileFeatures.createMenuBar());
        root.setLeft(this.shapeChooserPanel);
        root.setRight(this.colourChooserPanel.createMenuBar());
        root.setCenter(this.paintPanel);

        this.paintPanel.widthProperty().bind(root.widthProperty().multiply(0.7));
        this.paintPanel.heightProperty().bind(root.heightProperty());

        Scene scene = new Scene(root, 800, 400);
        stage.setScene(scene);
        stage.setTitle("Paint");
        stage.show();
    }

    public PaintModel getPaintModel() {
            return this.paintModel;
    }

    public void setFileFeatures(String fileFeatures) {
            this.paintPanel.setFileFeatures(fileFeatures);
    }

    public void setMode(String mode){
            this.paintPanel.setMode(mode);
    }
    public void setColourChooserPanel(Color colour) {
            this.paintPanel.setColourChooserPanel(colour);
    }

}
