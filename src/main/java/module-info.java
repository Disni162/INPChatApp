
module INPChatApp {

    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;

    opens lk.ijse.Controller to javafx.fxml;

    exports lk.ijse;
}
