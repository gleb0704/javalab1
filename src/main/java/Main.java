package com.example.lab1;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("ConverterView.fxml"));

        if (loader.getLocation() == null) {
            throw new RuntimeException("ошибка, файл не найден");
        }

        Scene scene = new Scene(loader.load(), 400, 450);
        stage.setTitle("Финансовый конвертер");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
