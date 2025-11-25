module com.senac.workshopadminconfig {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.base;
    requires javafx.graphics;
    requires jakarta.persistence;
    requires org.hibernate.orm.core;


    opens com.senac.workshopadminconfig to javafx.fxml;
    opens com.senac.workshopadminconfig.model to org.hibernate.orm.core;
    exports com.senac.workshopadminconfig;
    exports com.senac.workshopadminconfig.controller;
    opens com.senac.workshopadminconfig.controller to javafx.fxml;
}