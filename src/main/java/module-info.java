module org.example.wk09_githubissues_lab {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;

    opens org.example.wk09_githubissues_lab to javafx.fxml;
    exports org.example.wk09_githubissues_lab;
}