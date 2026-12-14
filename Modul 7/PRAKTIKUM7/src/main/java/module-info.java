module com.praktikum7.praktikum7 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.praktikum7.praktikum7 to javafx.fxml;
    opens com.praktikum7.praktikum7.controller to javafx.fxml;
    opens com.praktikum7.praktikum7.model to javafx.base;

    exports com.praktikum7.praktikum7;
}