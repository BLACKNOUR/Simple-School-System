module org.example.projectadv {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires com.oracle.database.jdbc;


    opens org.example.projectadv to javafx.fxml;
    exports org.example.projectadv;
}