// Java
package org.playground;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import org.playground.ui.BadgeBinder;

public class FloatingBadgeController {

    @FXML private Label badgeLabel;

    private final IntegerProperty notificationsCount = new SimpleIntegerProperty(0);
    private BadgeBinder.BindingHandle handle;

    @FXML
    private void initialize() {
        handle = BadgeBinder.bind(badgeLabel, badgeLabel, notificationsCount, true);
    }

    public IntegerProperty notificationsCountProperty() {
        return notificationsCount;
    }
}