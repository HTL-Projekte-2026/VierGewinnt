module com.example.viergewinnt {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.logging;

    opens com.example.viergewinnt to javafx.fxml;
    opens com.example.viergewinnt.frontend to javafx.fxml;
    exports com.example.viergewinnt;
    exports com.example.viergewinnt.backend;
}
