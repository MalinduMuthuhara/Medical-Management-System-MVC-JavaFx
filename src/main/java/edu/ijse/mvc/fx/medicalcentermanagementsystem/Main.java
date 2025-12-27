package edu.ijse.mvc.fx.medicalcentermanagementsystem;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
public class Main extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("Login.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1366, 768); stage.setTitle("Welcome !");
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }

}