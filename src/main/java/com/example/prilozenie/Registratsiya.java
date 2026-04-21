package com.example.prilozenie;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class Registratsiya {

    @FXML
    private TextField nameField;

    @FXML
    private TextField loginField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private PasswordField confirmPasswordField;

    @FXML
    private Button registerButton;

    @FXML
    private Button backButton;

    @FXML
    private void handleRegister() {
        String name = nameField.getText();
        String login = loginField.getText();
        String password = passwordField.getText();
        String confirmPassword = confirmPasswordField.getText();

        // Проверка заполнения полей
        if (name.isEmpty() || login.isEmpty() || password.isEmpty()) {
            System.out.println("Заполните все поля!");
            return;
        }

        // Проверка совпадения паролей
        if (!password.equals(confirmPassword)) {
            System.out.println("Пароли не совпадают!");
            return;
        }

        // Здесь добавить логику регистрации
        System.out.println("Регистрация: " + name + ", Логин: " + login);
        System.out.println("Регистрация успешна!");
    }

    @FXML
    private void handleBack() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("hello-view.fxml"));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setTitle("Главное меню");
            stage.setScene(new Scene(root, 400, 300));
            stage.show();

            // Закрываем текущее окно
            ((Stage) backButton.getScene().getWindow()).close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}