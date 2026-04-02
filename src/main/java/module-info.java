module com.example.geographyquiz {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.geographyquiz to javafx.fxml;
    exports com.example.geographyquiz;
}