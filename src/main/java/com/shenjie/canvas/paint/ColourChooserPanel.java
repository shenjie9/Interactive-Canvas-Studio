package com.shenjie.canvas.paint;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.paint.Color;
import javafx.geometry.Insets;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.BorderWidths;


public class ColourChooserPanel extends GridPane {
    private View view;
    private ColorPicker colourPicker;

    public ColourChooserPanel(View view) {
        this.view = view;
        this.colourPicker = new ColorPicker();
    }

    public ColorPicker createMenuBar() {
        colourPicker.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                System.out.println("Colour Chooser");
                Color colour = colourPicker.getValue();
                System.out.println("Change colour to " + colour);
                view.setColourChooserPanel(colour);
            }
        });
        return colourPicker;
    }
}