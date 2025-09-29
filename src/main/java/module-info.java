module org.example.crudatividade {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.crudatividade to javafx.fxml;
    opens org.example.crudatividade.Ex2 to javafx.fxml;
    opens org.example.crudatividade.Ex3 to javafx.fxml;
    opens org.example.crudatividade.Ex4 to javafx.fxml;
    opens org.example.crudatividade.Ex5 to javafx.fxml;

    exports org.example.crudatividade;
    exports org.example.crudatividade.Ex2;
    exports org.example.crudatividade.Ex3;
    exports org.example.crudatividade.Ex4;
    exports org.example.crudatividade.Ex5;

}