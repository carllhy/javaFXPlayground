package org.playground;

import javafx.fxml.FXML;

public class SettingsController implements ReceivesData<AppData> {
    private AppData appData;

    @FXML
    private void initialize() {
        // Initialize settings-related logic
        // If appData is injected later, handle it in setData(...)
    }

    @Override
    public void setData(AppData data) {
        this.appData = data;
        // For example: apply theme stored in appData
        // or prepare UI based on appData values.
    }
}