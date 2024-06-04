package gui;

import chess.board.Board;
import chess.board.Square;
import chess.move.MakeMove;
import chess.move.Move;
import chess.piece.Piece;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

/**
 * hlavna GUI trieda
 */
public class ChessGame extends Application {
    private Board chessBoard;
    private Piece movedPiece;
    private Square sourceSquare;
    private Square destinationSquare;
    private GridPane chessBoardPane;
    private Menu menu;
    private BorderPane root;
    private Timer whiteTimer;
    private Timer blackTimer;
    private Settings seting;
    private String lightSquare;
    private String darkSquare;
    private String lightPickedSquare;
    private String darkPickedSquare;
    private String loseColor;
    private Label whitePlayerLabel;
    private Label blackPlayerLabel;
    private Label whiteTimerLabel;
    private Label blackTimerLabel;
    private VBox timerBox;
    private VBox whiteTimerBox;
    private VBox blackTimerBox;

    /**
     * icializacia okna, jeho nastavenie a nastavenie celej hry
     * 
     * @param primaryStage - okno hry
     */
    @Override
    public void start(final Stage primaryStage) {
        primaryStage.setTitle("Chess");

        final Image icon = new Image("file:Assets/icon.png");
        primaryStage.getIcons().add(icon);

        this.lightSquare = "#ffffff";
        this.darkSquare = "#106040";
        this.lightPickedSquare = "#f0ff80";
        this.darkPickedSquare = "#ff6030";
        this.loseColor = "#ff0000";

        this.chessBoard = Board.startingPosition();
        this.chessBoardPane = new GridPane();

        this.menu = new Menu(this);
        this.seting = new Settings(this);
        this.root = new BorderPane();

        this.root.setCenter(this.chessBoardPane);
        this.root.setRight(this.menu);

        this.whitePlayerLabel = new Label("White PLayer");
        this.whitePlayerLabel.setFont(Font.font("Arial", FontWeight.BOLD, 25));

        this.blackPlayerLabel = new Label("Black PLayer");
        this.blackPlayerLabel.setFont(Font.font("Arial", FontWeight.BOLD, 25));

        this.whiteTimerLabel = new Label();
        this.whiteTimerLabel.setFont(Font.font("Arial", 15));

        this.blackTimerLabel = new Label();
        this.blackTimerLabel.setFont(Font.font("Arial", 15));

        this.whiteTimer = new Timer(this.whiteTimerLabel, () -> this.endOnTime(false));
        this.blackTimer = new Timer(this.blackTimerLabel, () -> this.endOnTime(true));

        this.whiteTimerBox = new VBox(10, this.whitePlayerLabel, this.whiteTimer.getTimerLabel());
        this.blackTimerBox = new VBox(10, this.blackPlayerLabel, this.blackTimer.getTimerLabel());

        this.whiteTimerBox.setAlignment(Pos.CENTER);
        this.blackTimerBox.setAlignment(Pos.CENTER);

        this.timerBox = new VBox(20, this.blackTimerBox, this.whiteTimerBox);
        this.timerBox.setPrefWidth(200);
        this.timerBox.setPrefHeight(600);
        this.timerBox.setAlignment(Pos.CENTER);

        this.drawBoard();

        final Scene scene = new Scene(this.root, 800, 600);
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();

    }

    /**
     * nastavenie action lestenera pre kazde policko na hracej ploche
     * 
     */
    private void setActionListener() {
        int id = 0;
        for (final Node square : this.chessBoardPane.getChildren()) {
            this.setPiece((StackPane)square, id);
            square.setOnMouseClicked(e -> {
                if (e.getButton() == MouseButton.PRIMARY) {
                    this.processClick(this.chessBoardPane.getChildren().indexOf(square));
                }
            });
            id++;
        }
    }

    /**
     * spracovanie pohybu figurky
     * 
     * @param squareId - id policka na sachovnici
     */
    private void processClick(final int squareId) {
        if (this.sourceSquare == null) {
            this.sourceSquare = this.chessBoard.getSquare(squareId);
            this.movedPiece = this.sourceSquare.getPiece();
            if (this.movedPiece == null
                    || this.movedPiece.getColor() != this.chessBoard.getCurrentPlayer().getColor()) {
                this.sourceSquare = null;
                this.movedPiece = null;
            } else {
                StackPane square = (StackPane)this.chessBoardPane.getChildren().get(squareId);
                for (final Move move : this.movedPiece.getMoves(this.chessBoard)) {
                    square = (StackPane)this.chessBoardPane.getChildren().get(move.getFinalPosition());
                    if (!move.execute().getCurrentPlayer().getOponent().isCheck()) {
                        this.setColorMovingPiece(square, move.getFinalPosition());
                    }
                }
            }
        } else {
            this.destinationSquare = this.chessBoard.getSquare(squareId);
            final Move newMove = MakeMove.createMove(
                    this.chessBoard,
                    this.sourceSquare.getPosition(),
                    this.destinationSquare.getPosition());
            final MakeMove makeMove = this.chessBoard.makeMove(newMove);
            if (makeMove.getIfIsLegal()) {
                this.chessBoard = makeMove.getBoard();
            }
            this.sourceSquare = null;
            this.destinationSquare = null;
            this.movedPiece = null;
            this.switchTimers();
            this.redrawBoard();
        }
    }

    /**
     * zmena casovacov pre hracov
     * 
     */
    private void switchTimers() {
        if (this.chessBoard.getCurrentPlayer().getColor() == chess.board.Color.WHITE) {
            this.blackTimer.stopTimer();
            this.whiteTimer.startTimer();
        } else {
            this.whiteTimer.stopTimer();
            this.blackTimer.startTimer();
        }
    }

    /**
     * pre kazde policko nastavi farby a figurkku volanim ostatnych metod
     * 
     */
    private void redrawBoard() {
        for (int i = 0; i < 64; i++) {
            final StackPane square = (StackPane)this.chessBoardPane.getChildren().get(i);
            this.setColor(square, i);
            this.setPiece(square, i);
        }
        if (this.chessBoard.getCurrentPlayer().isChesckMate()) {
            this.endGame(this.chessBoard);
            for (final Node square : this.chessBoardPane.getChildren()) {
                square.setOnMouseClicked(null);
            }
        } else if (this.chessBoard.getCurrentPlayer().isStaleMate()) {
            this.endGame(this.chessBoard);
            for (final Node square : this.chessBoardPane.getChildren()) {
                square.setOnMouseClicked(null);
            }
        }
    }

    /**
     * vykreslenie dosky
     * 
     */
    private void drawBoard() {
        this.chessBoardPane.getChildren().clear();
        for (int i = 0; i < 64; i++) {
            final StackPane square = new StackPane();
            square.setPrefSize(75, 75);
            this.setColor(square, i);
            this.chessBoardPane.add(square, i % 8, i / 8);
        }
        this.setActionListener();
    }

    /**
     * nastaveni hlavnej farby policka
     * 
     * @param square - policko ktoremu zmenime farbu
     * @param id     - id policka na zaklade ktoreho zmenime farbu
     */
    private void setColor(final StackPane square, final int id) {
        final int row = id / 8;
        if (id % 2 == row % 2) {
            square.setStyle("-fx-background-color: " + this.lightSquare + ";");
        } else {
            square.setStyle("-fx-background-color: " + this.darkSquare + ";");
        }
    }

    /**
     * nastavenie farny pre policka moznych tahov
     * 
     * @param square - policko ktoremu zmenime farbu
     * @param id     - id policka na zaklade ktoreho zmenime farbu
     */
    private void setColorMovingPiece(final StackPane square, final int id) {
        final int row = id / 8;
        if (id % 2 == row % 2) {
            square.setStyle("-fx-background-color: " + this.lightPickedSquare + ";");
        } else {
            square.setStyle("-fx-background-color: " + this.darkPickedSquare + ";");
        }
    }

    /**
     * na konci hry zvirazni policko krala prehrateho hraca, v pripade remizi
     * obydvoch kralov
     * 
     * @param id - id policka kde sa nachadza kral
     */
    public void setLoser(final int id) {
        final StackPane square = (StackPane)this.chessBoardPane.getChildren().get(id);
        square.setStyle("-fx-background-color: " + this.loseColor + ";");
    }

    /**
     * nastavi figurku na zadane policko
     * 
     * @param square - policko na ktore sa ma figurka nastavit
     * @param id     - id policka na zaklade ktoreho sa nastavi figurka
     */
    private void setPiece(final StackPane square, final int id) {
        square.getChildren().clear();
        if (!this.chessBoard.getSquare(id).isFree()) {
            try {
                final Image pieceImage = new Image(
                        "file:Assets/" + this.chessBoard.getSquare(id).getPiece().toString() + ".png");
                final ImageView pieceImageView = new ImageView(pieceImage);
                square.getChildren().add(pieceImageView);
            } catch (final Exception e) {
                System.out.println("Error loading piece image: " + e.getMessage());
            }
        }
    }

    /**
     * zacny novy hru a resetuje score
     * 
     */
    public void startNewGame() {
        this.menu.resetScore();
        this.restartGame();
    }

    /**
     * znovu spusti hru a nastavi vsetky potrebne atributy
     * 
     */
    public void restartGame() {
        this.chessBoard = Board.startingPosition();
        this.root.setRight(this.timerBox);
        this.setActionListener();
        this.whiteTimer.resetTimer();
        this.blackTimer.resetTimer();
        this.whiteTimer.startTimer();
    }

    /**
     * ukonci hru zastavenim casovacov, a zobrazi menu so score
     * 
     * @param board - doska na zaklade ktorej sa zobrazi score z vitaz
     */
    public void endGame(final Board board) {
        this.menu.endGame(board);
        this.root.setRight(this.menu);
        this.whiteTimer.stopTimer();
        this.blackTimer.stopTimer();
    }

    /**
     * pri vyprsani casu ukoci hru
     * 
     * @param isWhite - farba hraca ktoremu vyprsal cas
     */
    public void endOnTime(final boolean isWhite) {
        this.menu.timerEnd(isWhite);
        this.root.setRight(this.menu);
    }

    /**
     * priradi menu na pravu stranu okna
     */
    public void menu() {
        this.root.setRight(this.menu);
    }

    /**
     * priradi nastavenia na pravu stranu okna
     */
    public void settings() {
        this.root.setRight(this.seting);
    }

    /**
     * po zmene v nastaveniach zmeni farbu policok
     * 
     * @param color - farba na ktoru sa ma zmenit
     */
    public void setLightSquareColor(final Color color) {
        this.lightSquare = this.toHexString(color);
        this.redrawBoard();
    }

    /**
     * po zmene v nastaveniach zmeni farbu policok
     * 
     * @param color - farba na ktoru sa ma zmenit
     */
    public void setDarkSquareColor(final Color color) {
        this.darkSquare = this.toHexString(color);
        this.redrawBoard();
    }

    /**
     * po zmene v nastaveniach zmeni farbu policok
     * 
     * @param color - farba na ktoru sa ma zmenit
     */
    public void setLightPickedSquareColor(final Color color) {
        this.lightPickedSquare = this.toHexString(color);
        this.redrawBoard();
    }

    /**
     * po zmene v nastaveniach zmeni farbu policok
     * 
     * @param color - farba na ktoru sa ma zmenit
     */
    public void setDarkPickedSquareColor(final Color color) {
        this.darkPickedSquare = this.toHexString(color);
        this.redrawBoard();
    }

    /**
     * metoda pre prklad farby na string
     * 
     * @param color - farba na prevedenie na string
     * @return - farba v stringu
     */
    private String toHexString(final Color color) {
        return String.format("#%02X%02X%02X",
                (int)(color.getRed() * 255),
                (int)(color.getGreen() * 255),
                (int)(color.getBlue() * 255));
    }

    /**
     * po zmene casu v nastaveniach nastavi cas pre hru
     * 
     * @param time - cas na nastavenie
     */
    public void changeTimer(final int time) {
        this.whiteTimer.setMinutes(time);
        this.blackTimer.setMinutes(time);
        this.menu();
    }

    public static void main(final String[] args) {
        launch(args);
    }
}
