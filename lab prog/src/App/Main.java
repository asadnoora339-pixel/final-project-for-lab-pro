package App;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    public static Stage mainStage;

    @Override
    public void start(Stage stage) throws Exception {

        mainStage = stage;

        Parent root = FXMLLoader.load(
                getClass().getResource("/Views/Login.fxml")
        );

        Scene scene = new Scene(root);

        scene.getStylesheets().add(
                getClass().getResource("/style/style.css")
                        .toExternalForm()
        );

        stage.setTitle("GHADS Login");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    public static void changeScene(String fxmlPath, String title) {

        try {

            Parent root = FXMLLoader.load(
                    Main.class.getResource(fxmlPath)
            );

            Scene scene = new Scene(root);

            scene.getStylesheets().add(
                    Main.class.getResource("/style/style.css")
                            .toExternalForm()
            );

            mainStage.setTitle(title);
            mainStage.setScene(scene);
            mainStage.centerOnScreen();

        } catch (Exception e) {

            e.printStackTrace();

        }
    }

    public static void main(String[] args) {

        launch(args);

    }
}