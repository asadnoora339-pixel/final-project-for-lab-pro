package Controllers;

import App.Main;
import DAO.OrganizationDAO;
import javafx.fxml.FXML;
import javafx.scene.layout.VBox;
import javafx.scene.control.*;
import Models.Organization;

import java.util.Optional;

public class OrganizationManagementController {

    @FXML
    private VBox rootBox;

    @FXML
    private TextField txtName;

    @FXML
    private TextField txtType;

    @FXML
    private TextField txtContact;

    @FXML
    private TableView<Organization> tableOrganizations;

    private OrganizationDAO organizationDAO = new OrganizationDAO();

    @FXML
    public void initialize() {
        setupTable();
        loadOrganizations();
    }

    private void setupTable() {

        TableColumn<Organization, String> nameCol =
                new TableColumn<>("Name");

        nameCol.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getName()
                )
        );

        TableColumn<Organization, String> typeCol =
                new TableColumn<>("Type");

        typeCol.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getType()
                )
        );

        TableColumn<Organization, String> contactCol =
                new TableColumn<>("Contact Info");

        contactCol.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getContactInfo()
                )
        );

        tableOrganizations.getColumns().clear();
        tableOrganizations.getColumns().addAll(
                nameCol,
                typeCol,
                contactCol
        );

        tableOrganizations.setOnMouseClicked(event -> {

            Organization org =
                    tableOrganizations.getSelectionModel().getSelectedItem();

            if (org != null) {
                txtName.setText(org.getName());
                txtType.setText(org.getType());
                txtContact.setText(org.getContactInfo());
            }
        });
    }

    @FXML
    private void addOrganization() {

        if (!validateFields()) {
            return;
        }

        Organization org = new Organization(
                0,
                txtName.getText().trim(),
                txtType.getText().trim(),
                txtContact.getText().trim()
        );

        boolean result =
                organizationDAO.insertOrganization(org);

        if (result) {
            showAlert(Alert.AlertType.INFORMATION,
                    "Success",
                    "Organization added successfully.");
            loadOrganizations();
            resetFields();
        } else {
            showAlert(Alert.AlertType.ERROR,
                    "Error",
                    "Failed to add organization.");
        }
    }

    @FXML
    private void updateOrganization() {

        Organization selected =
                tableOrganizations.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert(Alert.AlertType.ERROR,
                    "Selection Error",
                    "Please select an organization.");
            return;
        }

        if (!validateFields()) {
            return;
        }

        Organization org = new Organization(
                selected.getOrgId(),
                txtName.getText().trim(),
                txtType.getText().trim(),
                txtContact.getText().trim()
        );

        boolean result =
                organizationDAO.updateOrganization(org);

        if (result) {
            showAlert(Alert.AlertType.INFORMATION,
                    "Success",
                    "Organization updated successfully.");
            loadOrganizations();
            resetFields();
        } else {
            showAlert(Alert.AlertType.ERROR,
                    "Error",
                    "Failed to update organization.");
        }
    }

    @FXML
    private void deleteOrganization() {

        Organization selected =
                tableOrganizations.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert(Alert.AlertType.ERROR,
                    "Selection Error",
                    "Please select an organization.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirm Delete");
        confirm.setHeaderText(null);
        confirm.setContentText(
                "Are you sure you want to delete this organization?"
        );

        Optional<ButtonType> result = confirm.showAndWait();

        if (result.isPresent()
                && result.get() == ButtonType.OK) {

            boolean deleted =
                    organizationDAO.deleteOrganization(
                            selected.getOrgId()
                    );

            if (deleted) {
                showAlert(Alert.AlertType.INFORMATION,
                        "Success",
                        "Organization deleted successfully.");
                loadOrganizations();
                resetFields();
            } else {
                showAlert(Alert.AlertType.ERROR,
                        "Error",
                        "Failed to delete organization.");
            }
        }
    }

    @FXML
    private void loadOrganizations() {
        tableOrganizations.getItems().setAll(
                organizationDAO.getAllOrganizations()
        );
    }

    @FXML
    private void resetFields() {
        txtName.clear();
        txtType.clear();
        txtContact.clear();
        tableOrganizations.getSelectionModel().clearSelection();
    }

    private boolean validateFields() {

        if (txtName.getText().trim().isEmpty()
                || txtType.getText().trim().isEmpty()
                || txtContact.getText().trim().isEmpty()) {

            showAlert(Alert.AlertType.ERROR,
                    "Validation Error",
                    "No empty fields are allowed.");

            return false;
        }

        return true;
    }

    @FXML
    private void goBack() {
        Main.changeScene(
                "/Views/AdminDashboard.fxml",
                "Admin Dashboard"
        );
    }

    @FXML
    private void exitSystem() {
        System.exit(0);
    }

    @FXML
    private void aboutApp() {
        showAlert(Alert.AlertType.INFORMATION,
                "About GHADS",
                "This screen allows the admin to manage organizations.");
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
        rootBox.setStyle(rootBox.getStyle()
                + "; -fx-background-color: #2b2b2b; -fx-text-fill: white;");
    }


    @FXML
    private void lightTheme() {
        rootBox.setStyle(rootBox.getStyle()
                + "; -fx-background-color: white; -fx-text-fill: black;");
    }

}