module org.example.cadveiculos {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens org.example.cadveiculos to javafx.fxml;
    exports org.example.cadveiculos;
}