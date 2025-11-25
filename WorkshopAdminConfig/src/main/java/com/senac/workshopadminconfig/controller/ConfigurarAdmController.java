package com.senac.workshopadminconfig.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class ConfigurarAdmController {

    @FXML private TextField txtNome;
    @FXML private TextField txtEmail;
    @FXML private TextField txtCpf;
    @FXML private PasswordField txtSenha;
    @FXML private PasswordField txtConfirmarSenha;

    private static final String API_URL = "http://localhost:8080/usuarios";

    public void salvarAdmin(ActionEvent event) {


        String senha = txtSenha.getText();
        String confirmar = txtConfirmarSenha.getText();

        if (senha == null || senha.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Atenção", "A senha não pode estar vazia.");
            return;
        }

        if (!senha.equals(confirmar)) {
            mostrarAlerta(Alert.AlertType.ERROR, "Erro de Validação", "As senhas não coincidem!");

            txtConfirmarSenha.setText("");
            return;
        }


        try {
            URL url = new URL(API_URL);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("POST");
            conn.setDoOutput(true);
            conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            conn.setRequestProperty("Accept", "application/json");

            String jsonInput = String.format(
                    "{\"nome\":\"%s\", \"email\":\"%s\", \"cpf\":\"%s\", \"senha\":\"%s\", \"role\":\"ROLE_ADMIN\"}",
                    txtNome.getText(),
                    txtEmail.getText(),
                    txtCpf.getText(),
                    senha
            );

            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = jsonInput.getBytes(StandardCharsets.UTF_8);
                os.write(input, 0, input.length);
            }

            int responseCode = conn.getResponseCode();

            if (responseCode == 200 || responseCode == 201) {
                mostrarAlerta(Alert.AlertType.INFORMATION, "Sucesso", "Administrador criado com sucesso!");
                limparCampos();
            } else {
                try (BufferedReader br = new BufferedReader(
                        new InputStreamReader(conn.getErrorStream(), StandardCharsets.UTF_8))) {
                    StringBuilder response = new StringBuilder();
                    String responseLine;
                    while ((responseLine = br.readLine()) != null) {
                        response.append(responseLine.trim());
                    }
                    mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Falha ao criar: " + response.toString());
                }
            }

            conn.disconnect();

        } catch (Exception e) {
            e.printStackTrace();
            mostrarAlerta(Alert.AlertType.ERROR, "Erro de Conexão", "Não foi possível conectar à API: " + e.getMessage());
        }
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensagem) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

    private void limparCampos() {
        txtNome.setText("");
        txtEmail.setText("");
        txtCpf.setText("");
        txtSenha.setText("");
        txtConfirmarSenha.setText("");
    }

    public void sair(){
        System.exit(0);
    }

    public void voltar(ActionEvent event) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/senac/workshopadminconfig/menu-view.fxml"));
        Scene scene = new Scene(loader.load());
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
    }
}