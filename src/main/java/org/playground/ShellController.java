package org.playground;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.StackPane;

public class ShellController {

    @FXML private StackPane centerHost;
    @FXML private Label statusLabel;
    @FXML private ProgressIndicator busy;

    @FXML
    private void initialize() {
        // Load default view
        showHome();

        // Register keyboard shortcuts after scene is ready
        Platform.runLater(() -> {
            var scene = centerHost.getScene();
            if (scene != null) {
                scene.getAccelerators().put(new KeyCodeCombination(KeyCode.DIGIT1, KeyCombination.CONTROL_DOWN), this::showHome);
                scene.getAccelerators().put(new KeyCodeCombination(KeyCode.DIGIT2, KeyCombination.CONTROL_DOWN), this::showReports);
                scene.getAccelerators().put(new KeyCodeCombination(KeyCode.DIGIT3, KeyCombination.CONTROL_DOWN), this::showSettings);
            }
        });
    }

    @FXML
    public void showHome() {
        loadIntoCenter("home.fxml");
        setStatus("Home loaded");
    }

    @FXML
    public void showReports() {
        loadIntoCenter("reports.fxml");
        setStatus("Reports loaded");
    }

    @FXML
    public void showSettings() {
        loadIntoCenter("settings.fxml");
        setStatus("Settings loaded");
    }

    @FXML
    private void showHelp() {
        setStatus("Press Ctrl+1/2/3 to switch views");
    }

    private void loadIntoCenter(String fxml) {
        setBusy(true);
        Platform.runLater(() -> {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource(fxml));
                Node view = loader.load();
                centerHost.getChildren().setAll(view);
            } catch (Exception e) {
                setStatus("Failed to load " + fxml);
                e.printStackTrace();
            } finally {
                setBusy(false);
            }
        });
    }

    private void setBusy(boolean value) {
        busy.setVisible(value);
    }

    private void setStatus(String msg) {
        statusLabel.setText(msg);
    }
}