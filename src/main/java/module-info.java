module cl.duoc.sympho_lab {
    requires javafx.controls;
    requires javafx.fxml;


    opens cl.duoc.sympho_lab to javafx.fxml;
    exports cl.duoc.sympho_lab;
}