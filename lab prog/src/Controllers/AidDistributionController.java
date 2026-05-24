package Controllers;

import App.Main;
import DAO.AidDistributionDAO;
import DAO.FamilyDAO;
import DAO.OrganizationDAO;
import Models.AidDistribution;
import Models.Family;
import Models.Organization;
import Models.User;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import util.Session;

import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;

public class AidDistributionController {

    @FXML private ComboBox<Family> cmbFamily;
    @FXML private ComboBox<String> cmbAidType;
    @FXML private DatePicker dpDistributionDate;
    @FXML private ComboBox<Organization> cmbSearchOrganization;
    @FXML private TableView<AidDistribution> tableDistributions;
    @FXML private VBox rootBox;

    private final FamilyDAO familyDAO = new FamilyDAO();
    private final AidDistributionDAO aidDAO = new AidDistributionDAO();
    private final OrganizationDAO organizationDAO = new OrganizationDAO();

    private int fontSize = 14;

    @FXML
    public void initialize() {
        setupTable();
        loadComboBoxes();
        dpDistributionDate.setValue(LocalDate.now());
        loadDistributions();
    }

    private void loadComboBoxes() {
        cmbFamily.setItems(FXCollections.observableArrayList(
                familyDAO.getVulnerableFamiliesFirst()
        ));

        cmbAidType.setItems(FXCollections.observableArrayList(
                "Food Basket",
                "Water",
                "Medicine",
                "Clothes",
                "Cash Assistance",
                "Shelter"
        ));

        cmbSearchOrganization.setItems(FXCollections.observableArrayList(
                organizationDAO.getAllOrganizations()
        ));
    }

    private void setupTable() {
        tableDistributions.getColumns().clear();

        TableColumn<AidDistribution, String> familyCol = new TableColumn<>("Family");
        familyCol.setCellValueFactory(data ->
                new SimpleStringProperty(
                        data.getValue().getFamily() != null
                                ? data.getValue().getFamily().getHeadFullName()
                                : ""
                )
        );

        TableColumn<AidDistribution, String> levelCol = new TableColumn<>("Vulnerability");
        levelCol.setCellValueFactory(data ->
                new SimpleStringProperty(
                        data.getValue().getFamily() != null
                                ? data.getValue().getFamily().getVulnerabilityLevel()
                                : ""
                )
        );

        TableColumn<AidDistribution, String> aidCol = new TableColumn<>("Aid Type");
        aidCol.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getAidType())
        );

        TableColumn<AidDistribution, String> orgCol = new TableColumn<>("Organization");
        orgCol.setCellValueFactory(data ->
                new SimpleStringProperty(
                        data.getValue().getOrganization() != null
                                ? data.getValue().getOrganization().getName()
                                : ""
                )
        );

        TableColumn<AidDistribution, String> coordinatorCol = new TableColumn<>("Coordinator");
        coordinatorCol.setCellValueFactory(data ->
                new SimpleStringProperty(
                        data.getValue().getUser() != null
                                ? data.getValue().getUser().getFullName()
                                : ""
                )
        );

        TableColumn<AidDistribution, String> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(data ->
                new SimpleStringProperty(
                        data.getValue().getDistributionDate() != null
                                ? data.getValue().getDistributionDate().toString()
                                : ""
                )
        );

        tableDistributions.getColumns().addAll(
                familyCol,
                levelCol,
                aidCol,
                orgCol,
                coordinatorCol,
                dateCol
        );

        tableDistributions.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
    }

    @FXML
    private void recordAid() {
        if (cmbFamily.getValue() == null ||
                cmbAidType.getValue() == null ||
                dpDistributionDate.getValue() == null) {

            showAlert(Alert.AlertType.ERROR,
                    "Validation Error",
                    "Please fill all fields.");
            return;
        }

        User currentUser = Session.getCurrentUser();

        if (currentUser == null || currentUser.getOrganization() == null) {
            showAlert(Alert.AlertType.ERROR,
                    "Error",
                    "No logged in user organization found.");
            return;
        }

        Family family = cmbFamily.getValue();
        String aidType = cmbAidType.getValue();

        if (aidDAO.hasDuplicateAid(family, aidType)) {
            String details = aidDAO.getDuplicateDetails(family, aidType);

            showAlert(Alert.AlertType.ERROR,
                    "Duplicate Aid Rejected",
                    details);
            return;
        }

        AidDistribution aid = new AidDistribution(
                0,
                family,
                currentUser,
                currentUser.getOrganization(),
                aidType,
                Date.valueOf(dpDistributionDate.getValue())
        );

        boolean result = aidDAO.insertDistribution(aid);

        if (result) {
            showAlert(Alert.AlertType.INFORMATION,
                    "Success",
                    "Aid distribution recorded successfully.");

            loadDistributions();
            resetFields();

        } else {
            showAlert(Alert.AlertType.ERROR,
                    "Error",
                    "Failed to record aid distribution.");
        }
    }

    @FXML
    private void searchByOrganization() {
        Organization selectedOrg = cmbSearchOrganization.getValue();

        if (selectedOrg == null) {
            showAlert(Alert.AlertType.ERROR,
                    "Validation Error",
                    "Please select an organization to search.");
            return;
        }

        ArrayList<AidDistribution> list =
                aidDAO.searchByOrganization(selectedOrg.getOrgId());

        tableDistributions.setItems(FXCollections.observableArrayList(list));
        tableDistributions.refresh();
    }

    @FXML
    private void loadDistributions() {
        User currentUser = Session.getCurrentUser();
        ArrayList<AidDistribution> list;

        if (currentUser != null &&
                currentUser.getRole().equalsIgnoreCase("COORDINATOR") &&
                currentUser.getOrganization() != null) {

            list = aidDAO.searchByOrganization(
                    currentUser.getOrganization().getOrgId()
            );

        } else {
            list = aidDAO.getAllDistributions();
        }

        tableDistributions.setItems(FXCollections.observableArrayList(list));
        tableDistributions.refresh();

        System.out.println("Loaded rows: " + list.size());
    }

    @FXML
    private void resetFields() {
        cmbFamily.setValue(null);
        cmbAidType.setValue(null);
        cmbSearchOrganization.setValue(null);
        dpDistributionDate.setValue(LocalDate.now());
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
                "This screen records aid distributions, checks duplicate aid, and allows searching by organization.");
    }

    @FXML
    private void smallFont() {
        fontSize = 12;
        rootBox.setStyle(rootBox.getStyle() + "; -fx-font-size: 12px;");
    }

    @FXML
    private void mediumFont() {
        fontSize = 14;
        rootBox.setStyle(rootBox.getStyle() + "; -fx-font-size: 14px;");
    }

    @FXML
    private void largeFont() {
        fontSize = 18;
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
                "-fx-background-color: #1f2937; -fx-font-size: "
                        + fontSize + "px;"
        );
    }

    @FXML
    private void lightTheme() {
        rootBox.setStyle(
                "-fx-background-color: #f4f6f9; -fx-font-size: "
                        + fontSize + "px;"
        );
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}