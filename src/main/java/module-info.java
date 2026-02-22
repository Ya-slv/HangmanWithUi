module com.example.hangmanwithui {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.hangmanwithui to javafx.fxml;
    exports com.example.hangmanwithui;
}