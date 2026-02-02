module com.example.calculadoratemperaturaa {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.calculadoratemperaturaa to javafx.fxml;
    exports com.example.calculadoratemperaturaa;
}