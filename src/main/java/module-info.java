module com.example.exercisejavafx {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.exercisejavafx to javafx.fxml;
    exports com.example.exercisejavafx;
}