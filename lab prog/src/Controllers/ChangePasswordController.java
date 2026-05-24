package Controllers;
import App.Main;
import DAO.UserDAO;
import Models.User;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.layout.VBox;
import util.Session;

public class ChangePasswordController {

    @FXML
    private VBox rootBox;

    @FXML
    private PasswordField txtCurrentPassword;

    @FXML
    private PasswordField txtNewPassword;

    @FXML
    private PasswordField txtConfirmPassword;

    private final UserDAO userDAO = new UserDAO();

    @FXML
    private void changePassword() {

        String current = txtCurrentPassword.getText().trim();
        String newPassword = txtNewPassword.getText().trim();
        String confirm = txtConfirmPassword.getText().trim();

        if (current.isEmpty() || newPassword.isEmpty() || confirm.isEmpty()) {

            showAlert(
                    Alert.AlertType.ERROR,
                    "Validation Error",
                    "No empty fields are allowed."
            );

            return;
        }

        if (newPassword.length() < 8) {

            showAlert(
                    Alert.AlertType.ERROR,
                    "Validation Error",
                    "Password must be at least 8 characters."
            );

            return;
        }

        if (!newPassword.equals(confirm)) {

            showAlert(
                    Alert.AlertType.ERROR,
                    "Validation Error",
                    "Passwords do not match."
            );

            return;
        }

        User currentUser = Session.getCurrentUser();

        boolean result = userDAO.changePassword(
                currentUser.getUserId(),
                current,
                newPassword
        );

        if (result) {

            showAlert(
                    Alert.AlertType.INFORMATION,
                    "Success",
                    "Password changed successfully."
            );

            resetFields();

        } else {

            showAlert(
                    Alert.AlertType.ERROR,
                    "Error",
                    "Current password is incorrect."
            );
        }
    }

    @FXML
    private void resetFields() {

        txtCurrentPassword.clear();
        txtNewPassword.clear();
        txtConfirmPassword.clear();
    }

    @FXML
    private void goBack() {

        User currentUser = Session.getCurrentUser();

        if (currentUser != null
                && currentUser.getRole().equalsIgnoreCase("ADMIN")) {

            Main.changeScene(
                    "/Views/AdminDashboard.fxml",
                    "Admin Dashboard"
            );

        } else {

            Main.changeScene(
                    "/Views/CoordinatorDashboard.fxml",
                    "Coordinator Dashboard"
            );
        }
    }

    @FXML
    private void smallFont() {

        rootBox.setStyle(
                rootBox.getStyle()
                        + "; -fx-font-size: 12px;"
        );
    }

    @FXML
    private void mediumFont() {

        rootBox.setStyle(
                rootBox.getStyle()
                        + "; -fx-font-size: 14px;"
        );
    }

    @FXML
    private void largeFont() {

        rootBox.setStyle(
                rootBox.getStyle()
                        + "; -fx-font-size: 18px;"
        );
    }

    @FXML
    private void arialFont() {

        rootBox.setStyle(
                rootBox.getStyle()
                        + "; -fx-font-family: Arial;"
        );
    }

    @FXML
    private void tahomaFont() {

        rootBox.setStyle(
                rootBox.getStyle()
                        + "; -fx-font-family: Tahoma;"
        );
    }

    @FXML
    private void verdanaFont() {

        rootBox.setStyle(
                rootBox.getStyle()
                        + "; -fx-font-family: Verdana;"
        );
    }

    @FXML
    private void darkTheme() {

        rootBox.setStyle(
                rootBox.getStyle()
                        + "; -fx-background-color: #2b2b2b;"
                        + " -fx-text-fill: white;"
        );
    }

    @FXML
    private void lightTheme() {

        rootBox.setStyle(
                rootBox.getStyle()
                        + "; -fx-background-color: white;"
                        + " -fx-text-fill: black;"
        );
    }

    @FXML
    private void exitSystem() {
        System.exit(0);
    }

    @FXML
    private void aboutApp() {

        showAlert(
                Alert.AlertType.INFORMATION,
                "About GHADS",
                "Gaza Humanitarian Aid Distribution System helps organizations coordinate aid distribution fairly and prevent duplicate assistance.\n\nDeveloper: NOORA"
        );
    }

    private void showAlert(Alert.AlertType type,
                           String title,
                           String message) {

        Alert alert = new Alert(type);

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }
}