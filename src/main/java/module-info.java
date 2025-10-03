module org.example.taskmanager1.App {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;

    opens org.example.taskmanager1.MVC.View to javafx.fxml;
    exports org.example.taskmanager1.App;
    exports org.example.taskmanager1.MVC.View;

}