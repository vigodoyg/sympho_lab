module cl.duoc.sympho_lab {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens cl.duoc.sympho_lab to javafx.fxml;
    opens cl.duoc.sympho_lab.controller to javafx.fxml;
    opens cl.duoc.sympho_lab.model to javafx.base;

    exports cl.duoc.sympho_lab;
    exports cl.duoc.sympho_lab.controller;
    exports cl.duoc.sympho_lab.model;
}