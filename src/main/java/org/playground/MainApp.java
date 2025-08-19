package org.playground;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.util.Objects;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        // "hello-view.fxml"
        // "contact-view.fxml"
        final String fxmlName = "contact-view.fxml";
//         final String fxmlName = "vbox-hbox.fxml";
//         final String fxmlName = "grid-pane.fxml";
//        final String fxmlName = "stack-pane.fxml";

        var fxmlUrl = Objects.requireNonNull(
                MainApp.class.getResource(fxmlName),
                "FXML '/org/playground/" + fxmlName + "' not found on the classpath. " +
                        "Ensure it is located at src/main/resources/org/playground/" + fxmlName
        );

        FXMLLoader fxmlLoader = new FXMLLoader(fxmlUrl);


        Scene scene = new Scene(fxmlLoader.load(), 400, 340);
        scene.getStylesheets().add(Objects.requireNonNull(
                MainApp.class.getResource("app.css"),
                "Stylesheet 'app.css' not found in resources folder"
        ).toExternalForm());
        stage.setTitle("Hello JavaFX");
        stage.setScene(scene);
        // Add application icons (multiple sizes recommended)
        stage.getIcons().addAll(
                new Image(Objects.requireNonNull(MainApp.class.getResourceAsStream("icons/app-128.png")))
        );

        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

}