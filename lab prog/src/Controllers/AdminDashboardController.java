package Controllers;

import App.Main;
import DAO.AidDistributionDAO;
import DAO.FamilyDAO;
import DAO.OrganizationDAO;
import DAO.UserDAO;
import Models.AidDistribution;
import Models.Family;
import Models.User;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import util.Session;

import java.util.ArrayList;
import java.util.HashSet;

public class AdminDashboardController {

    @FXML
    private Label lblOrganizations;

    @FXML
    private Label lblUsers;

    @FXML
    private Label lblFamilies;

    @FXML
    private Label lblServedFamilies;

    @FXML
    private Label lblNotServedFamilies;

    @FXML
    private TableView<User> tableUsers;

    @FXML
    private VBox rootBox;

    private UserDAO userDAO = new UserDAO();
    private OrganizationDAO organizationDAO = new OrganizationDAO();
    private FamilyDAO familyDAO = new FamilyDAO();
    private AidDistributionDAO aidDAO = new AidDistributionDAO();

    @FXML
    public void initialize() {
        loadStatistics();
        loadUsersTable();
    }

    private void loadStatistics() {

        ArrayList<Family> allFamilies =
                familyDAO.getAllFamilies();

        ArrayList<AidDistribution> allAid =
                aidDAO.getAllDistributions();

        HashSet<Integer> servedFamilyIds =
                new HashSet<>();

        for (AidDistribution aid : allAid) {
            servedFamilyIds.add(
                    aid.getFamily().getFamilyId()
            );
        }

        int coordinatorCount = 0;

        for (User user : userDAO.getAllUsers()) {
            if (user.getRole().equalsIgnoreCase("COORDINATOR")) {
                coordinatorCount++;
            }
        }

        lblOrganizations.setText(
                String.valueOf(
                        organizationDAO.getAllOrganizations().size()
                )
        );

        lblUsers.setText(
                String.valueOf(coordinatorCount)
        );

        lblFamilies.setText(
                String.valueOf(allFamilies.size())
        );

        lblServedFamilies.setText(
                String.valueOf(servedFamilyIds.size())
        );

        lblNotServedFamilies.setText(
                String.valueOf(
                        allFamilies.size() - servedFamilyIds.size()
                )
        );
    }

    private void loadUsersTable() {

        TableColumn<User, String> nameCol =
                new TableColumn<>("Full Name");

        nameCol.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getFullName()
                )
        );

        TableColumn<User, String> usernameCol =
                new TableColumn<>("Username");

        usernameCol.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getUsername()
                )
        );

        TableColumn<User, String> emailCol =
                new TableColumn<>("Email");

        emailCol.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getEmail()
                )
        );

        TableColumn<User, String> roleCol =
                new TableColumn<>("Role");

        roleCol.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getRole()
                )
        );

        tableUsers.getColumns().clear();

        tableUsers.getColumns().addAll(
                nameCol,
                usernameCol,
                emailCol,
                roleCol
        );

        ArrayList<User> coordinators = new ArrayList<>();

        for (User user : userDAO.getAllUsers()) {
            if (user.getRole().equalsIgnoreCase("COORDINATOR")) {
                coordinators.add(user);
            }
        }

        tableUsers.getItems().setAll(coordinators);
    }

    @FXML
    private void openUsers() {
        Main.changeScene(
                "/Views/UserManagement.fxml",
                "User Management"
        );
    }

    @FXML
    private void openOrganizations() {
        Main.changeScene(
                "/Views/OrganizationManagement.fxml",
                "Organization Management"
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
                "GHADS helps organizations coordinate aid distribution fairly "
                        + "and prevent duplicate assistance.\n\n"
                        + "Developer: NOORA ASHOUR"
        );

        alert.showAndWait();
    }
}