module org.example.sistemarentcar {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    //requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;
    requires com.google.gson;

    // Paquetes exportados para uso externo
    exports org.example.sistemarentcar;
    exports org.example.sistemarentcar.app;
    exports org.example.sistemarentcar.controladores;
    exports org.example.sistemarentcar.clases;

    // Paquetes abiertos para acceso reflejo (FXML y Gson)
    opens org.example.sistemarentcar to javafx.fxml;
    opens org.example.sistemarentcar.app to javafx.fxml;
    opens org.example.sistemarentcar.controladores to javafx.fxml;
    opens org.example.sistemarentcar.clases to com.google.gson;
}