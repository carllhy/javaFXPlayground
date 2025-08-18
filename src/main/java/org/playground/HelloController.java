package org.playground;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {
    @FXML private Label messageLabel;
    @FXML private TextField nameField;

    @FXML
    private void sayHello() {
        String name = nameField.getText();
        name = (name == null || name.isBlank()) ? "World" : name.trim();
        messageLabel.setText("Hello, " + name + "!");
    }
}
