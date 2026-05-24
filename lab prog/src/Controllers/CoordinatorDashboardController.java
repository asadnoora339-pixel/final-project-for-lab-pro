package Controllers;

import App.Main;
import DAO.AidDistributionDAO;
import DAO.FamilyDAO;
import Models.AidDistribution;
import Models.Family;
import Models.User;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import util.Session;

import java.util.HashSet;

public class CoordinatorDashboardController {

    @FXML
    private Label lblWelcome;

    @FXML
    private Label lblTotalFamilies;

    @FXML
    private Label lblServedFamilies;

    @FXML
    private Label lblNotServedFamilies;

    @FXML
    private TableView<Family> tableFamilies;

    @FXML
    private VBox rootBox;

    private FamilyDAO familyDAO = new FamilyDAO();
    private AidDistributionDAO aidDAO = new AidDistributionDAO();

    @FXML
    public void initialize() {
        loadStatistics();
        loadFamiliesTable();
    }

    private void loadStatistics() {

        User user = Session.getCurrentUser();

        if (user != null) {
            lblWelcome.setText("Welcome, " + user.getFullName());
        }

        lblTotalFamilies.setText(
                String.valueOf(familyDAO.getAllFamilies().size())
        );

        lblNotServedFamilies.setText(
                String.valueOf(familyDAO.getNotServedFamilies().size())
        );

        HashSet<Integer> servedFamilyIds = new HashSet<>();

        if (user != null && user.getOrganization() != null) {

            for (AidDistribution aid : aidDAO.searchByOrganization(
                    user.getOrganization().getOrgId())) {

                servedFamilyIds.add(
                        aid.getFamily().getFamilyId()
                );
            }
        }

        lblServedFamilies.setText(
                String.valueOf(servedFamilyIds.size())
        );
    }

    private void loadFamiliesTable() {

        TableColumn<Family, String> nameCol =
                new TableColumn<>("Head Name");

        nameCol.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getHeadFullName()
                )
        );

        TableColumn<Family, String> nationalCol =
                new TableColumn<>("National ID");

        nationalCol.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getNationalId()
                )
        );

        TableColumn<Family, String> levelCol =
                new TableColumn<>("Vulnerability");

        levelCol.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getVulnerabilityLevel()
                )
        );

        tableFamilies.getColumns().clear();

        tableFamilies.getColumns().addAll(
                nameCol,
                nationalCol,
                levelCol
        );

        tableFamilies.getItems().setAll(
                familyDAO.getVulnerableFamiliesFirst()
        );
    }

    @FXML
    private void openFamilies() {
        Main.changeScene(
                "/Views/FamilyManagement.fxml",
                "Family Management"
        );
    }

    @FXML
    private void openAidDistribution() {
        Main.changeScene(
                "/Views/AidDistribution.fxml",
                "Aid Distribution"
        );
    }

    @FXML
    private void openProfile() {
        Main.changeScene(
                "/Views/Profile.fxml",
                "Profile"
        );
    }

    @FXML
    private void openChangePassword() {
        Main.changeScene(
                "/Views/ChangePassword.fxml",
                "Change Password"
        );
    }

    @FXML
    private void logout() {
        Session.clearSession();

        Main.changeScene(
                "/Views/Login.fxml",
                "GHADS Login"
        );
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
        );
    }

    @FXML
    private void lightTheme() {
        rootBox.setStyle(
                rootBox.getStyle()
                        + "; -fx-background-color: white;"
        );
    }

    @FXML
    private void exitSystem() {
        System.exit(0);
    }

    @FXML
    private void aboutApp() {

        Alert alert =
                new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle("About GHADS");

        alert.setHeaderText(
                "Gaza Humanitarian Aid Distribution System"
        );

        alert.setContentText(
                "GHADS helps humanitarian organizations coordinate aid "
                        + "distribution fairly and prevent duplicate assistance.\n\n"
                        + "Developer: NOORA ASHOUR"
        );

        alert.showAndWait();
    }
}