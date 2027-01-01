package org.example.auctionca2;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.FileChooser;

import java.io.File;

/**
 * The File menu (Save / Load / Reset) is the same on every screen,
 * so the logic lives here and each controller just calls these methods.
 */
public class MenuActions {

    /** Asks for a file name and saves all system data to it. */
    public static void save() {
        FileChooser fc = new FileChooser();
        fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("CSV Files", "*.csv"));
        File file = fc.showSaveDialog(null);
        if (file == null) return;               // user pressed cancel
        try {
            CsvStorage.save(file);
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Save Error", e.getMessage());
        }
    }

    /** Loads a file, replacing the current data. Returns true if it worked. */
    public static boolean load() {
        FileChooser fc = new FileChooser();
        fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("CSV Files", "*.csv"));
        File file = fc.showOpenDialog(null);
        if (file == null) return false;
        try {
            CsvStorage.load(file);
            return true;
        } catch (Exception e) {                 // bad number, bad date, unreadable file...
            showAlert(Alert.AlertType.ERROR, "Load Error", "Could not read file: " + e.getMessage());
            return false;
        }
    }

    /** Clears ALL data after the user confirms. Returns true if it was cleared. */
    public static boolean reset() {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "This deletes all campsites, guests and bookings. Continue?",
                ButtonType.YES, ButtonType.NO);
        confirm.setHeaderText(null);
        if (confirm.showAndWait().orElse(ButtonType.NO) != ButtonType.YES) return false;
        DataStore.get().clearAll();
        return true;
    }

    private static void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
