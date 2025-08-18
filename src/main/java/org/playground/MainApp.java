package org.playground;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.Objects;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        var fxmlUrl = Objects.requireNonNull(
                MainApp.class.getResource("hello-view.fxml"),
                "FXML '/org/playground/hello-view.fxml' not found on the classpath. " +
                        "Ensure it is located at src/main/resources/org/playground/hello-view.fxml"
        );
        FXMLLoader fxmlLoader = new FXMLLoader(fxmlUrl);


        Scene scene = new Scene(fxmlLoader.load(), 400, 240);
        stage.setTitle("Hello JavaFX");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

}