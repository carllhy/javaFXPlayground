package org.playground;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.fxml.FXML;
import javafx.scene.control.ToggleButton;
import javafx.util.Duration;

import java.util.concurrent.ThreadLocalRandom;

public class StackPaneController {

    private final IntegerProperty notificationsCount = new SimpleIntegerProperty(0);

    @FXML private ToggleButton simulateToggle;

    private Timeline simulation;

    @FXML
    private void initialize() {
        // Build a 1s tick simulator; disabled by default
        simulation = new Timeline(
                new KeyFrame(Duration.seconds(1), e -> simulateTick())
        );
        simulation.setCycleCount(Timeline.INDEFINITE);
    }

    public void setNotificationsCount(int value) {
        notificationsCount.set(Math.max(0, value));
    }

    public int getNotificationsCount() {
        return notificationsCount.get();
    }

    public IntegerProperty notificationsCountProperty() {
        return notificationsCount;
    }

    @FXML
    private void addOne() { adjust(1); }

    @FXML
    private void removeOne() { adjust(-1); }

    @FXML
    private void addNinety() { adjust(90); }

    @FXML
    private void removeNinety() { adjust(-90); }

    @FXML
    private void resetCount() {
        notificationsCount.set(0);
    }

    @FXML
    private void toggleSimulation() {
        if (simulateToggle.isSelected()) {
            simulation.play();
        } else {
            simulation.stop();
        }
    }

    private void adjust(int delta) {
        int next = notificationsCount.get() + delta;
        if (next < 0) next = 0;
        // Soft cap to avoid runaway growth; tweak as desired
        if (next > 999) next = 999;
        notificationsCount.set(next);
    }

    private void simulateTick() {
        // Randomly add 0–3 or subtract 0–1, biased to increase
        ThreadLocalRandom r = ThreadLocalRandom.current();
        int up = r.nextInt(0, 4);     // 0..3
        int down = r.nextInt(0, 2);   // 0..1
        adjust(up - down);
    }

    public void dispose() {
        if (simulation != null) simulation.stop();
    }
}