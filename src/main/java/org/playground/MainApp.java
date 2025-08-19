package org.playground;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.image.Image;

import java.util.Objects;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        final String fxmlName = "shell.fxml";

        var fxmlUrl = Objects.requireNonNull(
                MainApp.class.getResource(fxmlName),
                "FXML '/org/playground/" + fxmlName + "' not found on the classpath. " +
                        "Ensure it is located at src/main/resources/org/playground/" + fxmlName
        );

        FXMLLoader fxmlLoader = new FXMLLoader(fxmlUrl);

        Scene scene = new Scene(fxmlLoader.load(), 900, 600);
        scene.getStylesheets().add(Objects.requireNonNull(
                MainApp.class.getResource("app.css"),
                "Stylesheet 'app.css' not found in resources folder"
        ).toExternalForm());
        stage.setTitle("Hello JavaFX");
        stage.setScene(scene);
        // Optional: app icons if you already added them
        try {
            stage.getIcons().addAll(
                    new Image(Objects.requireNonNull(MainApp.class.getResourceAsStream("icons/app-32.png")))
            );
        } catch (Exception ignored) { }
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

}