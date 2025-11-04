package lk.ijse.Controller;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.awt.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.net.Socket;

public class ClientController {

    @FXML
    private TextField MessageArea;

    @FXML
    private TextArea textArea;

    @FXML
    private TextField userName;


    @FXML
    void btnConnection(ActionEvent event) {

    }

    @FXML
    void BtnSendMessage(ActionEvent event) {
        try {
            String msg = MessageArea.getText();
            if (msg.isEmpty() || out == null) return;
            out.writeUTF(msg);
            out.flush();
            textArea.appendText("You: " + msg + "\n");
            MessageArea.clear();
        } catch (IOException e) {
            textArea.appendText("Error sending message.\n");
        }

    }

    private Socket socket;
    private DataOutputStream out;
    private DataInputStream in;
    private Window stage;

    public void initialize() { new Thread(this::connectToServer).start(); }


    private void connectToServer() {
        try {
            socket = new Socket("127.0.0.1", 7070);
            Platform.runLater(() -> textArea.appendText("Connected to server!\n"));

            in = new DataInputStream(socket.getInputStream());
            out = new DataOutputStream(socket.getOutputStream());

            while (true) {
                String message = in.readUTF();
                if (message.equals("TEXT")) {

                } else {
                    Platform.runLater(() -> textArea.appendText(message + "\n"));
                }
            }

        } catch (IOException e) {
            Platform.runLater(() -> textArea.appendText("Server connection lost.\n"));
        }
    }

}
