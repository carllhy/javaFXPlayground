package org.playground;

public class AppData {
    private String currentUser = "Guest";
    private String theme = "Light";

    public String getCurrentUser() { return currentUser; }
    public void setCurrentUser(String currentUser) { this.currentUser = currentUser; }

    public String getTheme() { return theme; }
    public void setTheme(String theme) { this.theme = theme; }
}