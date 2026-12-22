module com.example.locationvoiture {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires validatorfx;
    requires org.kordamp.bootstrapfx.core;
    requires java.sql;

    opens com.example.locationvoiture to javafx.fxml;
    opens model to javafx.base;

    exports com.example.locationvoiture;
}