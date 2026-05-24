package Controllers;

import App.Main;
import DAO.FamilyDAO;
import javafx.fxml.FXML;
import javafx.scene.layout.VBox;
import javafx.scene.control.*;
import Models.Family;
import util.Session;

import java.sql.Date;
import java.time.LocalDate;
import java.util.Optional;

public class FamilyManagementController {

    @FXML private VBox rootBox;
    @FXML private TextField txtHeadName;
    @FXML private TextField txtNationalId;
    @FXML private TextField txtPhone;
    @FXML private TextField txtLocation;
    @FXML private TextField txtFamilySize;
    @FXML private ComboBox<String> cmbVulnerability;
    @FXML private DatePicker dpRegistrationDate;
    @FXML private TableView<Family> tableFamilies;

    private FamilyDAO familyDAO = new FamilyDAO();

    @FXML
    public void initialize() {
        cmbVulnerability.getItems().addAll("HIGH", "MEDIUM", "LOW");
        dpRegistrationDate.setValue(LocalDate.now());

        setupTable();
        loadFamilies();
    }

    private void setupTable() {

        TableColumn<Family, String> nameCol = new TableColumn<>("Head Name");
        nameCol.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getHeadFullName()));

        TableColumn<Family, String> nationalCol = new TableColumn<>("National ID");
        nationalCol.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getNationalId()));

        TableColumn<Family, String> phoneCol = new TableColumn<>("Phone");
        phoneCol.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getPhone()));

        TableColumn<Family, String> locationCol = new TableColumn<>("Location");
        locationCol.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getLocation()));

        TableColumn<Family, String> sizeCol = new TableColumn<>("Size");
        sizeCol.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        String.valueOf(data.getValue().getFamilySize())));

        TableColumn<Family, String> levelCol = new TableColumn<>("Vulnerability");
        levelCol.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getVulnerabilityLevel()));

        TableColumn<Family, String> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        String.valueOf(data.getValue().getRegistrationDate())));

        tableFamilies.getColumns().clear();
        tableFamilies.getColumns().addAll(
                nameCol,
                nationalCol,
                phoneCol,
                locationCol,
                sizeCol,
                levelCol,
                dateCol
        );

        tableFamilies.setOnMouseClicked(event -> {

            Family family = tableFamilies.getSelectionModel().getSelectedItem();

            if (family != null) {
                txtHeadName.setText(family.getHeadFullName());
                txtNationalId.setText(family.getNationalId());
                txtPhone.setText(family.getPhone());
                txtLocation.setText(family.getLocation());
                txtFamilySize.setText(String.valueOf(family.getFamilySize()));
                cmbVulnerability.setValue(family.getVulnerabilityLevel());
                dpRegistrationDate.setValue(family.getRegistrationDate().toLocalDate());
            }
        });
    }

    @FXML
    private void addFamily() {

        if (!validateFields()) {
            return;
        }

        if (familyDAO.nationalIdExists(txtNationalId.getText().trim())) {
            showAlert(Alert.AlertType.ERROR,
                    "Duplicate Family",
                    "This national ID already exists.");
            return;
        }

        Family family = new Family(
                0,
                txtHeadName.getText().trim(),
                txtNationalId.getText().trim(),
                txtPhone.getText().trim(),
                txtLocation.getText().trim(),
                Integer.parseInt(txtFamilySize.getText().trim()),
                cmbVulnerability.getValue(),
                Date.valueOf(dpRegistrationDate.getValue())
        );

        boolean result = familyDAO.insertFamily(family);

        if (result) {
            showAlert(Alert.AlertType.INFORMATION, "Success", "Family added successfully.");
            loadFamilies();
            resetFields();
        } else {
            showAlert(Alert.AlertType.ERROR, "Error", "Failed to add family.");
        }
    }

    @FXML
    private void updateFamily() {

        Family selected = tableFamilies.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert(Alert.AlertType.ERROR,
                    "Selection Error",
                    "Please select a family from the table.");
            return;
        }

        if (!validateFields()) {
            return;
        }

        Family family = new Family(
                selected.getFamilyId(),
                txtHeadName.getText().trim(),
                txtNationalId.getText().trim(),
                txtPhone.getText().trim(),
                txtLocation.getText().trim(),
                Integer.parseInt(txtFamilySize.getText().trim()),
                cmbVulnerability.getValue(),
                Date.valueOf(dpRegistrationDate.getValue())
        );

        boolean result = familyDAO.updateFamily(family);

        if (result) {
            showAlert(Alert.AlertType.INFORMATION, "Success", "Family updated successfully.");
            loadFamilies();
            resetFields();
        } else {
            showAlert(Alert.AlertType.ERROR, "Error", "Failed to update family.");
        }
    }

    @FXML
    private void deleteFamily() {

        Family selected = tableFamilies.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert(Alert.AlertType.ERROR,
                    "Selection Error",
                    "Please select a family to delete.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirm Delete");
        confirm.setHeaderText(null);
        confirm.setContentText("Are you sure you want to delete this family?");

        Optional<ButtonType> result = confirm.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {

            boolean deleted = familyDAO.deleteFamily(selected.getFamilyId());

            if (deleted) {
                showAlert(Alert.AlertType.INFORMATION, "Success", "Family deleted successfully.");
                loadFamilies();
                resetFields();
            } else {
                showAlert(Alert.AlertType.ERROR, "Error", "Failed to delete family.");
            }
        }
    }

    @FXML
    private void resetFields() {
        txtHeadName.clear();
        txtNationalId.clear();
        txtPhone.clear();
        txtLocation.clear();
        txtFamilySize.clear();
        cmbVulnerability.setValue(null);
        dpRegistrationDate.setValue(LocalDate.now());
        tableFamilies.getSelectionModel().clearSelection();
    }

    @FXML
    private void loadFamilies() {
        tableFamilies.getItems().setAll(familyDAO.getAllFamilies());
    }

    private boolean validateFields() {

        if (txtHeadName.getText().trim().isEmpty()
                || txtNationalId.getText().trim().isEmpty()
                || txtPhone.getText().trim().isEmpty()
                || txtLocation.getText().trim().isEmpty()
                || txtFamilySize.getText().trim().isEmpty()
                || cmbVulnerability.getValue() == null
                || dpRegistrationDate.getValue() == null) {

            showAlert(Alert.AlertType.ERROR,
                    "Validation Error",
                    "No empty fields are allowed.");
            return false;
        }

        try {
            int size = Integer.parseInt(txtFamilySize.getText().trim());

            if (size <= 0) {
                showAlert(Alert.AlertType.ERROR,
                        "Validation Error",
                        "Family size must be greater than 0.");
                return false;
            }

        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR,
                    "Validation Error",
                    "Family size must be a number.");
            return false;
        }

        return true;
    }

    @FXML
    private void goBack() {

        if (Session.getCurrentUser().getRole().equalsIgnoreCase("ADMIN")) {
            Main.changeScene("/Views/AdminDashboard.fxml", "Admin Dashboard");
        } else {
            Main.changeScene("/Views/CoordinatorDashboard.fxml", "Coordinator Dashboard");
        }
    }

    @FXML
    private void exitSystem() {
        System.exit(0);
    }

    @FXML
    private void aboutApp() {
        showAlert(Alert.AlertType.INFORMATION,
                "About GHADS",
                "GHADS manages humanitarian aid distribution fairly.");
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