package Controllers;

import App.Main;
import DAO.OrganizationDAO;
import DAO.UserDAO;
import Models.Organization;
import Models.User;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;

import java.io.File;
import java.util.Optional;

public class UserManagementController {

    @FXML private VBox rootBox;

    @FXML private TextField txtFullName;
    @FXML private TextField txtUsername;
    @FXML private PasswordField txtPassword;
    @FXML private TextField txtEmail;
    @FXML private TextField txtPhoto;

    @FXML private ComboBox<String> cmbRole;
    @FXML private ComboBox<Organization> cmbOrganization;

    @FXML private ImageView imgUser;
    @FXML private TableView<User> tableUsers;

    private final UserDAO userDAO = new UserDAO();
    private final OrganizationDAO organizationDAO = new OrganizationDAO();

    @FXML
    public void initialize() {
        cmbRole.getItems().addAll("ADMIN", "COORDINATOR");
        cmbOrganization.getItems().setAll(organizationDAO.getAllOrganizations());

        setupTable();
        loadUsers();
    }

    private void setupTable() {
        TableColumn<User, String> nameCol = new TableColumn<>("Full Name");
        nameCol.setCellValueFactory(data ->
                new SimpleStringProperty(safe(data.getValue().getFullName()))
        );

        TableColumn<User, String> usernameCol = new TableColumn<>("Username");
        usernameCol.setCellValueFactory(data ->
                new SimpleStringProperty(safe(data.getValue().getUsername()))
        );

        TableColumn<User, String> emailCol = new TableColumn<>("Email");
        emailCol.setCellValueFactory(data ->
                new SimpleStringProperty(safe(data.getValue().getEmail()))
        );

        TableColumn<User, String> roleCol = new TableColumn<>("Role");
        roleCol.setCellValueFactory(data ->
                new SimpleStringProperty(safe(data.getValue().getRole()))
        );

        TableColumn<User, String> orgCol = new TableColumn<>("Organization");
        orgCol.setCellValueFactory(data -> {
            if (data.getValue().getOrganization() == null) {
                return new SimpleStringProperty("None");
            }
            return new SimpleStringProperty(safe(data.getValue().getOrganization().getName()));
        });

        TableColumn<User, String> photoCol = new TableColumn<>("Photo");
        photoCol.setCellValueFactory(data ->
                new SimpleStringProperty(safe(data.getValue().getPhoto()))
        );

        tableUsers.getColumns().clear();
        tableUsers.getColumns().addAll(nameCol, usernameCol, emailCol, roleCol, orgCol, photoCol);

        tableUsers.setOnMouseClicked(event -> {
            User user = tableUsers.getSelectionModel().getSelectedItem();

            if (user != null) {
                txtFullName.setText(safe(user.getFullName()));
                txtUsername.setText(safe(user.getUsername()));
                txtPassword.setText(safe(user.getPassword()));
                txtEmail.setText(safe(user.getEmail()));
                txtPhoto.setText(safe(user.getPhoto()));
                cmbRole.setValue(user.getRole());
                cmbOrganization.setValue(user.getOrganization());

                showSelectedImage(user.getPhoto());
            }
        });
    }

    @FXML
    private void choosePhoto() {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Choose User Photo");

        chooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg")
        );

        File file = chooser.showOpenDialog(rootBox.getScene().getWindow());

        if (file != null) {
            String path = file.getAbsolutePath();
            txtPhoto.setText(path);
            showSelectedImage(path);
        }
    }

    private void showSelectedImage(String path) {
        try {
            if (path == null || path.trim().isEmpty()) {
                imgUser.setImage(null);
                return;
            }

            File file = new File(path);

            if (file.exists()) {
                Image image = new Image(file.toURI().toString());
                imgUser.setImage(image);
            } else {
                imgUser.setImage(null);
            }

        } catch (Exception e) {
            imgUser.setImage(null);
        }
    }

    @FXML
    private void addUser() {
        if (!validateFields()) return;

        String fullName = getText(txtFullName);
        String username = getText(txtUsername);
        String password = getText(txtPassword);
        String email = getText(txtEmail);
        String photo = getText(txtPhoto);

        if (userDAO.usernameExists(username)) {
            showAlert(Alert.AlertType.ERROR, "Duplicate Username", "Username already exists.");
            return;
        }

        if (userDAO.emailExists(email)) {
            showAlert(Alert.AlertType.ERROR, "Duplicate Email", "Email already exists.");
            return;
        }

        User user = new User(
                0,
                fullName,
                username,
                password,
                email,
                cmbRole.getValue(),
                photo,
                cmbOrganization.getValue()
        );

        boolean result = userDAO.insertUser(user);

        if (result) {
            showAlert(Alert.AlertType.INFORMATION, "Success", "User added successfully.");
            loadUsers();
            resetFields();
        } else {
            showAlert(Alert.AlertType.ERROR, "Error", "Failed to add user.");
        }
    }

    @FXML
    private void updateUser() {
        User selected = tableUsers.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert(Alert.AlertType.ERROR, "Selection Error", "Please select a user.");
            return;
        }

        if (!validateFields()) return;

        User user = new User(
                selected.getUserId(),
                getText(txtFullName),
                getText(txtUsername),
                getText(txtPassword),
                getText(txtEmail),
                cmbRole.getValue(),
                getText(txtPhoto),
                cmbOrganization.getValue()
        );

        boolean result = userDAO.updateUser(user);

        if (result) {
            showAlert(Alert.AlertType.INFORMATION, "Success", "User updated successfully.");
            loadUsers();
            resetFields();
        } else {
            showAlert(Alert.AlertType.ERROR, "Error", "Failed to update user.");
        }
    }

    @FXML
    private void deleteUser() {
        User selected = tableUsers.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert(Alert.AlertType.ERROR, "Selection Error", "Please select a user.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirm Delete");
        confirm.setHeaderText(null);
        confirm.setContentText("Are you sure you want to delete this user?");

        Optional<ButtonType> result = confirm.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {
            boolean deleted = userDAO.deleteUser(selected.getUserId());

            if (deleted) {
                showAlert(Alert.AlertType.INFORMATION, "Success", "User deleted successfully.");
                loadUsers();
                resetFields();
            } else {
                showAlert(Alert.AlertType.ERROR, "Error", "Failed to delete user.");
            }
        }
    }

    @FXML
    private void loadUsers() {
        tableUsers.getItems().setAll(userDAO.getAllUsers());
    }

    @FXML
    private void resetFields() {
        txtFullName.clear();
        txtUsername.clear();
        txtPassword.clear();
        txtEmail.clear();
        txtPhoto.clear();

        cmbRole.setValue(null);
        cmbOrganization.setValue(null);

        imgUser.setImage(null);
        tableUsers.getSelectionModel().clearSelection();
    }

    private boolean validateFields() {
        if (getText(txtFullName).isEmpty()
                || getText(txtUsername).isEmpty()
                || getText(txtPassword).isEmpty()
                || getText(txtEmail).isEmpty()
                || cmbRole.getValue() == null) {

            showAlert(Alert.AlertType.ERROR, "Validation Error", "No empty fields are allowed.");
            return false;
        }

        if (getText(txtPassword).length() < 8) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Password must be at least 8 characters.");
            return false;
        }

        if (cmbRole.getValue().equals("COORDINATOR") && cmbOrganization.getValue() == null) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Coordinator must have an organization.");
            return false;
        }

        return true;
    }

    @FXML
    private void goBack() {
        Main.changeScene("/Views/AdminDashboard.fxml", "Admin Dashboard");
    }

    @FXML
    private void exitSystem() {
        System.exit(0);
    }

    @FXML
    private void aboutApp() {
        showAlert(Alert.AlertType.INFORMATION, "About GHADS",
                "This screen allows the admin to manage users and upload user photos.");
    }

    private String getText(TextField field) {
        return field.getText() == null ? "" : field.getText().trim();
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

    @FXML private void smallFont() {
        rootBox.setStyle(rootBox.getStyle() + "; -fx-font-size: 12px;");
    }

    @FXML private void mediumFont() {
        rootBox.setStyle(rootBox.getStyle() + "; -fx-font-size: 14px;");
    }

    @FXML private void largeFont() {
        rootBox.setStyle(rootBox.getStyle() + "; -fx-font-size: 18px;");
    }

    @FXML private void arialFont() {
        rootBox.setStyle(rootBox.getStyle() + "; -fx-font-family: Arial;");
    }

    @FXML private void tahomaFont() {
        rootBox.setStyle(rootBox.getStyle() + "; -fx-font-family: Tahoma;");
    }

    @FXML private void verdanaFont() {
        rootBox.setStyle(rootBox.getStyle() + "; -fx-font-family: Verdana;");
    }

    @FXML private void darkTheme() {
        rootBox.setStyle(rootBox.getStyle()
                + "; -fx-background-color: #2b2b2b; -fx-text-fill: white;");
    }

    @FXML private void lightTheme() {
        rootBox.setStyle(rootBox.getStyle()
                + "; -fx-background-color: white; -fx-text-fill: black;");
    }
}