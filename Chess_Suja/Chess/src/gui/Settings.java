package gui;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

/**
 * GUI trieda pre zobrazenie nastaveni
 */
public class Settings extends VBox {

    private Label setingLabel;
    private Label ligthSquareLabel;
    private Label darkSquareLabel;
    private Label darkPickedSquareLabel;
    private Label lightPickedSquareLabel;
    private Button menuButton;
    private final ChessGame game;
    private ColorPicker lightSquareColorPicker;
    private ColorPicker darkSquareColorPicker;
    private ColorPicker lightPickedSquareColorPicker;
    private ColorPicker darkPickedSquareColorPicker;
    private VBox lightSquareVBox;
    private VBox darkSquareVBox;
    private VBox lightPickedSquareVBox;
    private VBox darkPickedSquareVBox;
    private Button timerButton;
    private Label timerLabel;
    private Spinner<Integer> timerSpinner;
    private VBox timerVBox;

    /**
     * konstruktor v ktorom nastavime vlastnosti celych nastaveni
     * 
     * @param game - aktualna hra
     */
    public Settings(final ChessGame game) {
        this.game = game;
        this.setPrefWidth(200);
        this.setPrefHeight(600);
        this.setTranslateY(50);
        this.setAlignment(Pos.TOP_CENTER);
        this.setSpacing(25);
        this.initComponents();
    }

    /**
     * inicializuje vsetky komponenty
     */
    private void initComponents() {
        this.setingLabel = new Label("Settings");
        this.setingLabel.setFont(Font.font("Calibri", FontWeight.BOLD, 30));

        this.ligthSquareLabel = new Label("Light Square Color");
        this.ligthSquareLabel.setFont(Font.font("Calibri", 15));
        this.darkSquareLabel = new Label("Dark Square Color");
        this.darkSquareLabel.setFont(Font.font("Calibri", 15));
        this.lightPickedSquareLabel = new Label("Light Picked Square Color");
        this.lightPickedSquareLabel.setFont(Font.font("Calibri", 15));
        this.darkPickedSquareLabel = new Label("Dark Picked Square Color");
        this.darkPickedSquareLabel.setFont(Font.font("Calibri", 15));

        this.timerLabel = new Label("Timer Duration");
        this.timerLabel.setFont(Font.font("Calibri", FontWeight.BOLD, 15));

        this.lightSquareColorPicker = new ColorPicker(Color.valueOf("#ffffff"));
        this.darkSquareColorPicker = new ColorPicker(Color.valueOf("#106040"));
        this.lightPickedSquareColorPicker = new ColorPicker(Color.valueOf("#f0ff80"));
        this.darkPickedSquareColorPicker = new ColorPicker(Color.valueOf("#ff6030"));

        this.timerSpinner = new Spinner<>();
        this.timerSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 59, 10));

        this.menuButton = new Button("Menu");
        this.menuButton.setOnAction(e -> {
            this.game.menu();
        });

        this.timerButton = new Button("Set Timer");
        this.timerButton.setOnAction(e -> {
            this.game.changeTimer((int)this.timerSpinner.getValue());
        });

        this.lightSquareVBox = new VBox();
        this.lightSquareVBox.getChildren().addAll(this.ligthSquareLabel, this.lightSquareColorPicker);
        this.lightSquareVBox.setSpacing(5);
        this.lightSquareVBox.setAlignment(Pos.CENTER);

        this.darkSquareVBox = new VBox();
        this.darkSquareVBox.getChildren().addAll(this.darkSquareLabel, this.darkSquareColorPicker);
        this.darkSquareVBox.setSpacing(5);
        this.darkSquareVBox.setAlignment(Pos.CENTER);

        this.lightPickedSquareVBox = new VBox();
        this.lightPickedSquareVBox.getChildren().addAll(this.lightPickedSquareLabel, this.lightPickedSquareColorPicker);
        this.lightPickedSquareVBox.setSpacing(5);
        this.lightPickedSquareVBox.setAlignment(Pos.CENTER);

        this.darkPickedSquareVBox = new VBox();
        this.darkPickedSquareVBox.getChildren().addAll(this.darkPickedSquareLabel, this.darkPickedSquareColorPicker);
        this.darkPickedSquareVBox.setSpacing(5);
        this.darkPickedSquareVBox.setAlignment(Pos.CENTER);

        this.timerVBox = new VBox();
        this.timerVBox.getChildren().addAll(this.timerLabel, this.timerSpinner, this.timerButton);
        this.timerVBox.setSpacing(5);
        this.timerVBox.setAlignment(Pos.CENTER);

        this.lightSquareColorPicker
                .setOnAction(e -> this.game.setLightSquareColor(this.lightSquareColorPicker.getValue()));
        this.darkSquareColorPicker
                .setOnAction(e -> this.game.setDarkSquareColor(this.darkSquareColorPicker.getValue()));
        this.lightPickedSquareColorPicker
                .setOnAction(e -> this.game.setLightPickedSquareColor(this.lightPickedSquareColorPicker.getValue()));
        this.darkPickedSquareColorPicker
                .setOnAction(e -> this.game.setDarkPickedSquareColor(this.darkPickedSquareColorPicker.getValue()));

        this.getChildren().addAll(this.setingLabel, this.lightSquareVBox, this.darkSquareVBox, this.lightPickedSquareVBox,
                this.darkPickedSquareVBox, this.timerVBox, this.menuButton);
    }
}
