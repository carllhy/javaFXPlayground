package org.playground;

/**
 * - This pattern makes data passing explicit and type-safe.
 * - Controllers that do not need data don’t implement the interface and are unaffected.
 * - setData is called after the FXML is loaded, ensuring @FXML fields are injected and available.
 * - Using Platform.runLater inside the loader ensures setData runs on the FX thread,
 * which is safe if your setData touches UI. If your controllers guarantee setData won’t touch UI,
 * you could call it directly in the background thread, but the FX-thread call is the safer default.
 * This gives you a consistent, maintainable way to pass data to any child controller whenever you switch views.
 * If you later expand AppData (e.g., current user, permissions, locale, preferences),
 * all controllers can access it through the same contract. .
 * @param <T>
 */
public interface ReceivesData<T> {
    void setData(T data);
}