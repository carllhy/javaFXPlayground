package org.playground;

import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class ContactController {

    @FXML private TextField nameField;
    @FXML private TextField emailField;
    @FXML private CheckBox subscribeCheck;
    @FXML private Label messageLabel;

    @FXML
    private void initialize() {
        // Clear message when user edits fields
        nameField.textProperty().addListener((obs, o, n) -> clearMessage());
        emailField.textProperty().addListener((obs, o, n) -> clearMessage());
        subscribeCheck.selectedProperty().addListener((obs, o, n) -> clearMessage());
    }

    @FXML
    private void submit() {
        String name = safeTrim(nameField.getText());
        String email = safeTrim(emailField.getText());

        // Validate
        if (name.isEmpty()) {
            showError("Please enter your name.");
            return;
        }
        if (!isValidEmail(email)) {
            showError("Please enter a valid email address.");
            return;
        }

        boolean subscribed = subscribeCheck.isSelected();
        showSuccess("Thanks, " + name + "! We'll contact you at " + email +
                (subscribed ? " and subscribe you to the newsletter." : "."));
    }

    private static String safeTrim(String s) {
        return s == null ? "" : s.trim();
    }

    private boolean isValidEmail(String email) {
        // Simple, pragmatic email check for demo purposes
        return email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]{2,}$");
    }

    private void showError(String msg) {
        messageLabel.setText(msg);
        messageLabel.setStyle("-fx-text-fill: crimson; -fx-font-weight: normal;");
    }

    private void showSuccess(String msg) {
        messageLabel.setText(msg);
        messageLabel.setStyle("-fx-text-fill: #2e7d32; -fx-font-weight: bold;");
    }

    private void clearMessage() {
        messageLabel.setText("");
        messageLabel.setStyle("-fx-text-fill: inherit;");
    }

}
