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

    // Controllers from included FXMLs
    @FXML private StackPaneController badgeBoxController;
    @FXML private FloatingBadgeController floatingBadgeController;


    @FXML
    private void initialize() {
        // Clear message when user edits fields
        nameField.textProperty().addListener((obs, o, n) -> clearMessage());
        emailField.textProperty().addListener((obs, o, n) -> clearMessage());
        subscribeCheck.selectedProperty().addListener((obs, o, n) -> clearMessage());
        // Keep floating overlay badge in sync with the in-content badge
        if (badgeBoxController != null && floatingBadgeController != null) {
            floatingBadgeController.notificationsCountProperty()
                    .bindBidirectional(badgeBoxController.notificationsCountProperty());
        }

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
        messageLabel.getStyleClass().removeAll("message-success", "message-error");
        messageLabel.getStyleClass().add("message-error");
    }

    private void showSuccess(String msg) {
        messageLabel.setText(msg);
        messageLabel.getStyleClass().removeAll("message-success", "message-error");
        messageLabel.getStyleClass().add("message-success");
    }

    private void clearMessage() {
        messageLabel.setText("");
        messageLabel.getStyleClass().removeAll("message-success", "message-error");
    }


}
