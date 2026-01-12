package com.example;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class PrimaryController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label messageLabel;

    @FXML
    private void handleLogin() throws IOException {
        String username = usernameField.getText();
        String password = passwordField.getText();

        if (username.equals("admin") && password.equals("123")) {
            messageLabel.setText("Login berhasil!");
            messageLabel.setStyle("-fx-text-fill: green;");

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("secondary.fxml")
            );
            Parent root = loader.load();

            Stage stage = (Stage) usernameField.getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle("Form Kedua");

        } else {
            messageLabel.setText("Username atau password salah!");
            messageLabel.setStyle("-fx-text-fill: red;");
        }
    }
}
