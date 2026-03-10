package com.example.exercisejavafx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LoginApp extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        // โหลดไฟล์ FXML มาแสดงผล
        VBox root = FXMLLoader.load(getClass().getResource("login.fxml"));
        primaryStage.setTitle("User Login");
        primaryStage.setScene(new Scene(root, 450, 250));
        primaryStage.show();
    }
    public static void main(String[] args) { launch(args); }
}