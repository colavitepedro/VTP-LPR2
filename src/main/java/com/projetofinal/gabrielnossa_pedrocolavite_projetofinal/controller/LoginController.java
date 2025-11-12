package com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.controller;

import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.App;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.exception.AutenticacaoException;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.exception.RegraNegocioException;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.factory.SessaoUsuario;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.model.Usuario;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.service.UsuarioService;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;

public class LoginController {
    
    @FXML
    private TextField txtEmail;
    
    @FXML
    private PasswordField txtSenha;
    
    @FXML
    private Button btnLogin;
    
    @FXML
    private Button btnCadastrar;
    
    @FXML
    private Label lblMensagem;
    
    private UsuarioService usuarioService;

    public LoginController() {
        this.usuarioService = new UsuarioService();
    }

    @FXML
    private void initialize() {
        lblMensagem.setText("");
    }

    @FXML
    private void handleLogin() {
        try {
            String email = txtEmail.getText();
            String senha = txtSenha.getText();
            
            Usuario usuario = usuarioService.autenticar(email, senha);
            
            SessaoUsuario.getInstancia().setUsuarioLogado(usuario);
            
            mostrarAlertaSucesso("Login realizado com sucesso!");
            
            navegarParaTelaPrincipal();
            
        } catch (AutenticacaoException e) {
            mostrarAlertaErro("Erro de Autenticação", e.getMessage());
        } catch (NumberFormatException e) {
            mostrarAlertaErro("Erro de Formato", "Dados inválidos informados.");
        } catch (Exception e) {
            mostrarAlertaErro("Erro", "Erro inesperado ao fazer login: " + e.getMessage());
        }
    }

    @FXML
    private void handleCadastrar() {
        try {
            String email = txtEmail.getText();
            String senha = txtSenha.getText();
            
            if (email.isEmpty() || senha.isEmpty()) {
                mostrarAlertaErro("Campos Obrigatórios", "Email e senha são obrigatórios.");
                return;
            }
            
            String nome = email.split("@")[0];
            
            usuarioService.cadastrarUsuario(nome, email, senha);
            
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Cadastro Realizado");
            alert.setHeaderText("Usuário cadastrado com sucesso!");
            alert.setContentText("Deseja fazer login agora?");
            
            alert.showAndWait().ifPresent(response -> {
                if (response == ButtonType.OK) {
                    handleLogin();
                }
            });
            
        } catch (RegraNegocioException e) {
            mostrarAlertaErro("Erro de Validação", e.getMessage());
        } catch (Exception e) {
            mostrarAlertaErro("Erro", "Erro ao cadastrar usuário: " + e.getMessage());
        }
    }

    private void navegarParaTelaPrincipal() {
        try {
            App.setRoot("telaPrincipal");
        } catch (IOException e) {
            mostrarAlertaErro("Erro de Navegação", "Não foi possível carregar a tela principal.");
        }
    }

    private void mostrarAlertaErro(String titulo, String mensagem) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

    private void mostrarAlertaSucesso(String mensagem) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Sucesso");
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }
}
