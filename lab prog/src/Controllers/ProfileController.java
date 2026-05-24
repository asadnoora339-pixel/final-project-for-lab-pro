package Controllers;

import App.Main;
import DAO.UserDAO;
import Models.User;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import util.Session;

import java.io.File;

public class ProfileController {

    @FXML
    private VBox rootBox;

    @FXML
    private TextField txtFullName;

    @FXML
    private TextField txtUsername;

    @FXML
    private TextField txtEmail;

    @FXML
    private TextField txtPhoto;

    @FXML
    private ImageView imageView;

    private final UserDAO userDAO = new UserDAO();
    private User currentUser;

    @FXML
    public void initialize() {
        currentUser = Session.getCurrentUser();

        if (currentUser != null) {
            txtFullName.setText(safe(currentUser.getFullName()));
            txtUsername.setText(safe(currentUser.getUsername()));
            txtEmail.setText(safe(currentUser.getEmail()));
            txtPhoto.setText(safe(currentUser.getPhoto()));

            loadImage(currentUser.getPhoto());
        }
    }

    @FXML
    private void choosePhoto() {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Choose Profile Photo");

        chooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter(
                        "Image Files",
                        "*.png",
                        "*.jpg",
                        "*.jpeg"
                )
        );

        File file = chooser.showOpenDialog(null);

        if (file != null) {
            txtPhoto.setText(file.getAbsolutePath());
            loadImage(file.getAbsolutePath());
        }
    }

    @FXML
    private void updateProfile() {
        if (currentUser == null) {
            showAlert(
                    Alert.AlertType.ERROR,
                    "Error",
                    "No logged in user found."
            );
            return;
        }

        String fullName = safe(txtFullName.getText()).trim();
        String username = safe(txtUsername.getText()).trim();
        String email = safe(txtEmail.getText()).trim();
        String photo = safe(txtPhoto.getText()).trim();

        if (fullName.isEmpty()
                || username.isEmpty()
                || email.isEmpty()) {

            showAlert(
                    Alert.AlertType.ERROR,
                    "Validation Error",
                    "No empty fields are allowed."
            );
            return;
        }

        if (!email.contains("@") || !email.contains(".")) {
            showAlert(
                    Alert.AlertType.ERROR,
                    "Validation Error",
                    "Please enter a valid email address."
            );
            return;
        }

        if (userDAO.emailExistsForAnotherUser(email, currentUser.getUserId())) {
            showAlert(
                    Alert.AlertType.ERROR,
                    "Duplicate Email",
                    "Email already exists."
            );
            return;
        }

        currentUser.setFullName(fullName);
        currentUser.setUsername(username);
        currentUser.setEmail(email);
        currentUser.setPhoto(photo);

        boolean result = userDAO.updateUser(currentUser);

        if (result) {
            Session.setCurrentUser(currentUser);

            showAlert(
                    Alert.AlertType.INFORMATION,
                    "Success",
                    "Profile updated successfully."
            );

            loadImage(photo);

        } else {
            showAlert(
                    Alert.AlertType.ERROR,
                    "Error",
                    "Failed to update profile."
            );
        }
    }

    private void loadImage(String path) {
        try {
            String safePath = safe(path).trim();

            if (!safePath.isEmpty()) {
                File file = new File(safePath);

                if (file.exists()) {
                    Image image = new Image(file.toURI().toString());
                    imageView.setImage(image);
                }
            }

        } catch (Exception e) {
            System.out.println("Image not loaded.");
        }
    }

    @FXML
    private void goBack() {
        Main.changeScene(
                "/Views/CoordinatorDashboard.fxml",
                "Coordinator Dashboard"
        );
    }

    @FXML
    private void smallFont() {
        rootBox.setStyle(rootBox.getStyle() + "; -fx-font-size: 12px;");
    }

    @FXML
    private void mediumFont() {
        rootBox.setStyle(rootBox.getStyle() + "; -fx-font-size: 14px;");
    }

    @FXML
    private void largeFont() {
        rootBox.setStyle(rootBox.getStyle() + "; -fx-font-size: 18px;");
    }

    @FXML
    private void arialFont() {
        rootBox.setStyle(rootBox.getStyle() + "; -fx-font-family: Arial;");
    }

    @FXML
    private void tahomaFont() {
        rootBox.setStyle(rootBox.getStyle() + "; -fx-font-family: Tahoma;");
    }

    @FXML
    private void verdanaFont() {
        rootBox.setStyle(rootBox.getStyle() + "; -fx-font-family: Verdana;");
    }

    @FXML
    private void darkTheme() {
        rootBox.setStyle(
                rootBox.getStyle()
                        + "; -fx-background-color: #2b2b2b; -fx-text-fill: white;"
        );
    }

    @FXML
    private void lightTheme() {
        rootBox.setStyle(
                rootBox.getStyle()
                        + "; -fx-background-color: white; -fx-text-fill: black;"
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

    private String safe(String value) {
        return value == null ? "" : value;
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}