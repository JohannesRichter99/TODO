module local.todoapp {
    requires javafx.controls;
    requires javafx.fxml;


    opens local.todoapp to javafx.fxml;
    exports local.todoapp;
}