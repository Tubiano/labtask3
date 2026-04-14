module com.mycompany.labtask3 {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.labtask3 to javafx.fxml;
    exports com.mycompany.labtask3;
}
