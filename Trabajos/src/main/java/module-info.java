module com.example.trabajos {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.example.trabajos to javafx.fxml;
    exports com.example.trabajos;
}