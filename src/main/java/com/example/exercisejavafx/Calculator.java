package com.example.exercisejavafx;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Calculator extends Application {
    @Override
    public void start(Stage primaryStage) {

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(15));
        grid.setVgap(10);
        grid.setHgap(10);

        TextField num1Field = new TextField();
        TextField num2Field = new TextField();
        TextField resultField = new TextField();
        resultField.setEditable(false);

        grid.add(new Label("First operand:"), 0, 0);
        grid.add(num1Field, 1, 0);
        grid.add(new Label("Second operand:"), 0, 1);
        grid.add(num2Field, 1, 1);

        Button btnAdd = new Button("Add");
        Button btnSub = new Button("Subtract");
        Button btnMul = new Button("Multiply");
        Button btnDiv = new Button("Divide");


        HBox btnBox = new HBox(5, btnAdd, btnSub, btnMul, btnDiv);
        grid.add(btnBox, 0, 2, 2, 1);

        grid.add(new Label("Result:"), 0, 3);
        grid.add(resultField, 1, 3);

        btnAdd.setOnAction(e -> {
            try {
                double val1 = Double.parseDouble(num1Field.getText());
                double val2 = Double.parseDouble(num2Field.getText());
                resultField.setText(String.valueOf(val1 + val2));
            } catch (NumberFormatException ex) {
                resultField.setText("Error");
            }
        });

        Scene scene = new Scene(grid, 350, 200);
        primaryStage.setTitle("Calculator");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
