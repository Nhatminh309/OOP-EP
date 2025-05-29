package isd.aims.main;

import java.io.IOException;

import isd.aims.main.utils.Configs;
import isd.aims.main.views.home.HomeForm;
import javafx.animation.FadeTransition;
import javafx.application.Application;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.util.Duration;

public class App extends Application {
    @Override
    public void start(Stage primaryStage) {
        try {
            // Splash screen
            StackPane splashRoot = FXMLLoader.load(getClass().getResource(Configs.SPLASH_SCREEN_PATH));
            Scene splashScene = new Scene(splashRoot);
            primaryStage.setScene(splashScene);
            primaryStage.show();

            // Fade in
            FadeTransition fadeIn = new FadeTransition(Duration.seconds(2), splashRoot);
            fadeIn.setFromValue(0);
            fadeIn.setToValue(1);

            // Fade out
            FadeTransition fadeOut = new FadeTransition(Duration.seconds(1), splashRoot);
            fadeOut.setFromValue(1);
            fadeOut.setToValue(0);

            fadeIn.setOnFinished(e -> fadeOut.play());
            fadeOut.setOnFinished(e -> {
                try {
                    // Load role selection
                    Scene roleScene = new Scene(
                            FXMLLoader.load(getClass().getResource(Configs.ROLE_SELECTION_PATH))
                    );
                    primaryStage.setScene(roleScene);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            });

            fadeIn.play();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
