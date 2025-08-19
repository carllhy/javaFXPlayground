
package org.playground.ui;

import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanExpression;
import javafx.beans.binding.StringExpression;
import javafx.beans.value.ObservableNumberValue;
import javafx.scene.Node;
import javafx.scene.control.Labeled;

import java.util.Objects;

/**
 * Binds a badge's text and visibility to a numeric notifications count.
 * Features:
 * - Text shows the current count (optionally capped as "99+").
 * - Auto-hides the badge when count == 0.
 * - Also binds managedProperty() to match visibleProperty() so the badge
 *   does not occupy layout space when hidden.
 * Usage:
 *   // In your controller's initialize():
 *   handle = BadgeBinder.bind(badgeContainer, badgeLabel, notificationsCount, true);
 *   // When done (e.g., controller cleanup):
 *   handle.close(); // unbinds all properties
 */
public final class BadgeBinder {

    private BadgeBinder() {}

    /**
     * Bind with default behavior (auto-hide at zero, no capping).
     */
    public static BindingHandle bind(Node badgeContainer,
                                     Labeled badgeLabel,
                                     ObservableNumberValue notificationsCount) {
        return bind(badgeContainer, badgeLabel, notificationsCount, false);
    }

    /**
     * Bind with optional "99+" capping.
     *
     * @param badgeContainer  the wrapper node of the badge (e.g., StackPane/Group)
     * @param badgeLabel      the label that displays the count
     * @param notificationsCount the observable integer count
     * @param capAt99Plus     when true, shows "99+" for counts > 99
     * @return a handle you can close() to unbind everything
     */
    public static BindingHandle bind(Node badgeContainer,
                                     Labeled badgeLabel,
                                     ObservableNumberValue notificationsCount,
                                     boolean capAt99Plus) {
        Objects.requireNonNull(badgeContainer, "badgeContainer");
        Objects.requireNonNull(badgeLabel, "badgeLabel");
        Objects.requireNonNull(notificationsCount, "notificationsCount");

        // Build text expression with optional "99+"
        BooleanExpression over99 = Bindings.greaterThan(notificationsCount, 99);
        StringExpression textExpr = capAt99Plus
                ? Bindings.when(over99).then("99+").otherwise(Bindings.format("%d", notificationsCount))
                : Bindings.format("%d", notificationsCount);

        badgeLabel.textProperty().bind(textExpr);

        // Auto-hide at zero and remove from layout
        BooleanExpression hasAny = Bindings.greaterThan(notificationsCount, 0);
        badgeContainer.visibleProperty().bind(hasAny);
        badgeContainer.managedProperty().bind(badgeContainer.visibleProperty());

        return new BindingHandle(badgeContainer, badgeLabel);
    }

    /**
     * Allows unbinding all properties when you no longer need the binding.
     */
    public static final class BindingHandle implements AutoCloseable {
        private final Node container;
        private final Labeled label;
        private boolean closed;

        private BindingHandle(Node container, Labeled label) {
            this.container = container;
            this.label = label;
        }

        @Override
        public void close() {
            if (closed) return;
            closed = true;
            try { label.textProperty().unbind(); } catch (Exception ignored) {}
            try { container.visibleProperty().unbind(); } catch (Exception ignored) {}
            try { container.managedProperty().unbind(); } catch (Exception ignored) {}
        }
    }
}
