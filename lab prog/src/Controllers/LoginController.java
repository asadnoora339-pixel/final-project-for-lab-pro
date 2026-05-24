package Controllers;

import App.Main;
import DAO.UserDAO;
import Models.User;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import util.Session;

public class LoginController {

    @FXML
    private VBox rootBox;

    @FXML
    private TextField txtUsername;

    @FXML
    private PasswordField txtPassword;

    private final UserDAO userDAO = new UserDAO();

    private String currentFont = "Arial";
    private String currentSize = "-fx-font-size: 14px;";
    private String currentTheme =
            "-fx-background-color: white; -fx-text-fill: black;";

    @FXML
    void login(ActionEvent event) {

        String username = getText(txtUsername);
        String password = getText(txtPassword);

        if (username.isEmpty() || password.isEmpty()) {

            showAlert(
                    Alert.AlertType.ERROR,
                    "Validation Error",
                    "Please fill all fields."
            );

            return;
        }

        User user = userDAO.login(username, password);

        if (user == null) {

            showAlert(
                    Alert.AlertType.ERROR,
                    "Login Failed",
                    "Invalid username or password."
            );

            return;
        }

        Session.setCurrentUser(user);

        if (user.getRole().equalsIgnoreCase("ADMIN")) {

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
        currentSize = "-fx-font-size: 12px;";
        applyStyle();
    }

    @FXML
    private void mediumFont() {
        currentSize = "-fx-font-size: 14px;";
        applyStyle();
    }

    @FXML
    private void largeFont() {
        currentSize = "-fx-font-size: 18px;";
        applyStyle();
    }

    @FXML
    private void arialFont() {
        currentFont = "Arial";
        applyStyle();
    }

    @FXML
    private void tahomaFont() {
        currentFont = "Tahoma";
        applyStyle();
    }

    @FXML
    private void verdanaFont() {
        currentFont = "Verdana";
        applyStyle();
    }

    @FXML
    private void darkTheme() {
        currentTheme =
                "-fx-background-color: #2b2b2b; -fx-text-fill: white;";
        applyStyle();
    }

    @FXML
    private void lightTheme() {
        currentTheme =
                "-fx-background-color: white; -fx-text-fill: black;";
        applyStyle();
    }

    private void applyStyle() {
        rootBox.setStyle(
                currentTheme
                        + currentSize
                        + "-fx-font-family: " + currentFont + ";"
        );

        txtUsername.setStyle(
                currentSize
                        + "-fx-font-family: " + currentFont + ";"
        );

        txtPassword.setStyle(
                currentSize
                        + "-fx-font-family: " + currentFont + ";"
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
                "Gaza Humanitarian Aid Distribution System helps organizations coordinate aid distribution fairly and prevent duplicate assistance.\n\nDeveloper: NOORA ASHOUR"
        );
    }

    private String getText(TextField field) {
        return field.getText() == null ? "" : field.getText().trim();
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