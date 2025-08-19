package org.playground;

import javafx.fxml.FXML;

public class HomeController implements ReceivesData<AppData> {
    private AppData appData;

    @FXML
    private void initialize() {
        // Initialize home-specific UI if needed
        // If appData is already injected, you can use it here.
        // Otherwise, it will be available after setData(...) is called.
    }

    @Override
    public void setData(AppData data) {
        this.appData = data;
        // Use appData as needed, e.g., update UI labels, etc.
    }
}