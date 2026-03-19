package org.example.cadveiculos;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginController {
    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private Label errorLabel;

    private UserDAO userDAO = new UserDAO();

    @FXML
    private void handleLogin() {
        String username = usernameField.getText();
        String password = passwordField.getText();

        User user = userDAO.authenticate(username, password);
        if (user != null) {
            try {
                Stage stage = (Stage) usernameField.getScene().getWindow();
                if ("admin".equals(user.getRole())) {
                    FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("admin-view.fxml"));
                    Scene scene = new Scene(fxmlLoader.load(), 800, 600);
                    stage.setScene(scene);
                } else {
                    FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("user-view.fxml"));
                    Scene scene = new Scene(fxmlLoader.load(), 800, 600);
                    stage.setScene(scene);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            errorLabel.setText("Invalid username or password");
        }
    }
}
