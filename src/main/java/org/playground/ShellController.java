package org.playground;

import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.layout.StackPane;

import java.net.URL;
import java.util.Objects;

public class ShellController {

    @FXML private StackPane centerHost;
    @FXML private ProgressIndicator centerBusy;
    @FXML private Label statusLabel;

    private final AppData appData = new AppData();

    @FXML
    private void initialize() {
        loadCenterView("home.fxml", "Ready");
    }

    @FXML private void showHome()     { loadCenterView("home.fxml", "Home loaded"); }
    @FXML private void showReports()  { loadCenterView("reports.fxml", "Reports loaded"); }
    @FXML private void showSettings() { loadCenterView("settings.fxml", "Settings loaded"); }

    @FXML
    private void showHelp() {
        statusLabel.setText("Help: Switch between views using the buttons on the left.");
    }

    private void loadCenterView(String resourceName, String successStatus) {
        setBusy(true);
        statusLabel.setText("Loading...");

        Task<Parent> loadTask = new Task<>() {
            @Override
            protected Parent call() throws Exception {
                URL url = Objects.requireNonNull(
                        ShellController.class.getResource(resourceName),
                        "FXML '" + resourceName + "' not found under /org/playground/"
                );
                FXMLLoader loader = new FXMLLoader(url);
                Parent root = loader.load();

                Object childController = loader.getController();
                if (childController instanceof ReceivesData<?> rd) {
                    // Type-safe cast path for our AppData
                    @SuppressWarnings("unchecked")
                    ReceivesData<AppData> receiver = (ReceivesData<AppData>) rd;
                    // Inject data on FX thread (safe for controllers touching UI)
                    Platform.runLater(() -> receiver.setData(appData));
                }

                return root;
            }
        };

        loadTask.setOnSucceeded(e -> {
            centerHost.getChildren().setAll(loadTask.getValue(), centerBusy);
            setBusy(false);
            statusLabel.setText(successStatus);
        });
        loadTask.setOnFailed(e -> {
            setBusy(false);
            Throwable ex = loadTask.getException();
            Label error = new Label("Error loading view: " + (ex != null ? ex.getMessage() : "Unknown error"));
            error.getStyleClass().add("error-text");
            centerHost.getChildren().setAll(error, centerBusy);
            statusLabel.setText("Failed to load: " + resourceName);
        });

        Thread t = new Thread(loadTask, "load-" + resourceName);
        t.setDaemon(true);
        t.start();
    }

    private void setBusy(boolean value) {
        if (!Platform.isFxApplicationThread()) {
            Platform.runLater(() -> setBusy(value));
            return;
        }
        centerBusy.setVisible(value);
        centerBusy.setManaged(value);
    }
}