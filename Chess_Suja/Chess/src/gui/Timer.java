package gui;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.util.Duration;

/**
 * GUI trieda pre zobrazenie jednotlivych casovacov hracov
 */
public class Timer extends VBox {
    private final Timeline timeline;
    private int minutes;
    private int seconds;
    private int defaultMinutes;
    private int defaultSeconds;
    private Label timerLabel;
    private Runnable onTimeOut;

    /**
     * konstruktor pre nastaveni vlastnosti celeho timeru
     * 
     * @param timerLabel - label pre zobrazenie casu
     * @param onTimeOut  - metoda ktora sa vykovna po skonceni casu
     */
    public Timer(Label timerLabel, Runnable onTimeOut) {
        this.onTimeOut = onTimeOut;
        this.minutes = 10;
        this.defaultMinutes = 10;
        this.seconds = 0;
        this.defaultSeconds = 0;
        this.timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> this.updateTimer()));
        this.timeline.setCycleCount(Animation.INDEFINITE);
        this.timerLabel = timerLabel;
        this.timerLabel.setFont(Font.font("Arial", 15));
        this.updateDisplay();
    }

    /**
     * spustenie casovaca
     */
    public void startTimer() {
        this.timeline.play();
    }

    /**
     * pozastavenie casovaca
     */
    public void stopTimer() {
        this.timeline.stop();
    }

    /**
     * reset casovaca
     */
    public void resetTimer() {
        this.minutes = this.defaultMinutes;
        this.seconds = this.defaultSeconds;
        this.updateDisplay();
    }

    /**
     * nastavenie vlastnej dlzky casovaca
     * 
     * @param minutes - nastaveni pociatocnej dlky hry
     */
    public void setMinutes(final int minutes) {
        this.minutes = minutes;
        this.defaultMinutes = minutes;
        this.updateDisplay();
    }

    /**
     * aktualizacia casovaca kazdu sekuudu
     */
    private void updateTimer() {
        if (this.minutes == 0 && this.seconds == 0) {
            this.stopTimer();
            this.onTimeOut.run();
        } else {
            if (this.seconds == 0) {
                this.minutes--;
                this.seconds = 59;
            } else {
                this.seconds--;
            }
            this.updateDisplay();
        }
    }

    /**
     * zmena casu na displeji
     */
    private void updateDisplay() {
        this.timerLabel.setText(String.format("%02d:%02d", this.minutes, this.seconds));
    }

    /**
     * vrati casovu hodnotu celeho casovaca
     * 
     * @return timerLabel
     */
    public Label getTimerLabel() {
        return this.timerLabel;
    }

}
