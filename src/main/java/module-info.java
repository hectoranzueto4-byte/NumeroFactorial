module com.yazidsystems.numerofactorial {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.yazidsystems.numerofactorial to javafx.fxml;
    exports com.yazidsystems.numerofactorial;
    exports com.yazidsystems.numerofactorial.controller;
    opens com.yazidsystems.numerofactorial.controller to javafx.fxml;
}