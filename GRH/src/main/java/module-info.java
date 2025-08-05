module com.example.grh {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;
    requires java.sql;

    opens com.example.grh to javafx.fxml;
    exports com.example.grh;
    exports com.example.grh.model;
    opens com.example.grh.model to javafx.fxml;
    exports com.example.grh.controller;
    opens com.example.grh.controller to javafx.fxml;
}