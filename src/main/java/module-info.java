module com.example.newjavafxproject {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;


    opens com.example.newjavafxproject to javafx.fxml;
    exports com.example.newjavafxproject;
}