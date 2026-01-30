module org.example.actividadfinalalquilercoches {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.actividadfinalalquilercoches to javafx.fxml;
    exports org.example.actividadfinalalquilercoches;
}