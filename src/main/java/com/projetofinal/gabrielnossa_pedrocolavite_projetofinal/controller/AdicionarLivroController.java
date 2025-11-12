package com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.controller;

import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.App;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.exception.RegraNegocioException;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.exception.ValidacaoException;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.model.Livro;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.service.CatalogoService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;

public class AdicionarLivroController {
    
    @FXML
    private TextField txtTitulo;
    
    @FXML
    private TextField txtAutor;
    
    @FXML
    private ComboBox<String> comboGenero;
    
    @FXML
    private TextField txtAno;
    
    @FXML
    private TextField txtEditora;
    
    @FXML
    private TextField txtIsbn;
    
    @FXML
    private TextField txtNumeroPaginas;
    
    @FXML
    private TextField txtPaginasLidas;
    
    @FXML
    private TextField txtAvaliacao;
    
    @FXML
    private ComboBox<String> comboStatus;
    
    @FXML
    private TextArea txtObservacoes;
    
    @FXML
    private TextField txtImagemUrl;
    
    private CatalogoService catalogoService;
    private Stage stage;
    private Runnable onSalvoCallback;

    public AdicionarLivroController() {
        this.catalogoService = new CatalogoService();
    }
    
    public void setStage(Stage stage) {
        this.stage = stage;
    }
    
    public void setOnSalvoCallback(Runnable callback) {
        this.onSalvoCallback = callback;
    }

    @FXML
    private void initialize() {
        configurarComboGenero();
        configurarComboStatus();
    }

    private void configurarComboGenero() {
        comboGenero.setItems(FXCollections.observableArrayList(
            "Autoajuda",
            "Aventura",
            "Biografia",
            "Ciência",
            "Clássico",
            "Crônica",
            "Distopia",
            "Fantasia",
            "Ficção",
            "Ficção Científica",
            "História",
            "Horror",
            "Infantil",
            "Literatura Brasileira",
            "Literatura Estrangeira",
            "Mistério",
            "Não-ficção",
            "Poesia",
            "Policial",
            "Romance",
            "Suspense",
            "Terror",
            "Thriller"
        ));
    }

    private void configurarComboStatus() {
        comboStatus.setItems(FXCollections.observableArrayList(
            "Quero Ler", "Lendo", "Lido", "Abandonado"
        ));
        comboStatus.setValue("Quero Ler");
    }

    @FXML
    private void handleSalvar() {
        try {
            Livro livro = new Livro();
            
            livro.setTitulo(txtTitulo.getText());
            livro.setGenero(comboGenero.getValue());
            livro.setAnoLancamento(parseInteger(txtAno.getText(), "Ano de Publicação"));
            livro.setStatus(comboStatus.getValue());
            
            String autorText = txtAutor.getText();
            if (!autorText.isEmpty()) {
                livro.setAutor(autorText);
            }
            
            String editoraText = txtEditora.getText();
            if (!editoraText.isEmpty()) {
                livro.setEditora(editoraText);
            }
            
            String isbnText = txtIsbn.getText();
            if (!isbnText.isEmpty()) {
                livro.setIsbn(isbnText);
            }
            
            String numeroPaginasText = txtNumeroPaginas.getText();
            if (!numeroPaginasText.isEmpty()) {
                livro.setNumeroPaginas(parseInteger(numeroPaginasText, "Número de Páginas"));
            }
            
            String paginasLidasText = txtPaginasLidas.getText();
            if (!paginasLidasText.isEmpty()) {
                livro.setPaginasLidas(parseInteger(paginasLidasText, "Páginas Lidas"));
            }
            
            String avaliacaoText = txtAvaliacao.getText();
            if (!avaliacaoText.isEmpty()) {
                livro.setAvaliacao(parseDouble(avaliacaoText, "Avaliação"));
            }
            
            String observacoesText = txtObservacoes.getText();
            if (!observacoesText.isEmpty()) {
                livro.setObservacoes(observacoesText);
            }
            
            String imagemUrlText = txtImagemUrl.getText();
            if (!imagemUrlText.isEmpty()) {
                livro.setImagemUrl(imagemUrlText);
            }
            
            catalogoService.adicionarItem(livro);
            
            mostrarAlertaSucesso("Livro adicionado com sucesso!");
            
            if (onSalvoCallback != null) {
                onSalvoCallback.run();
            }
            
            voltarParaTelaPrincipal();
            
        } catch (ValidacaoException e) {
            mostrarAlertaErro("Erro de Validação", e.getMessage());
        } catch (RegraNegocioException e) {
            mostrarAlertaErro("Erro", e.getMessage());
        }
    }

    @FXML
    private void handleCancelar() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Cancelar");
        alert.setHeaderText("Deseja realmente cancelar?");
        alert.setContentText("Os dados não serão salvos.");
        
        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                voltarParaTelaPrincipal();
            }
        });
    }

    @FXML
    private void handleProcurarImagem() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Selecionar Imagem de Capa");
        
        fileChooser.getExtensionFilters().addAll(
            new FileChooser.ExtensionFilter("Imagens", "*.jpg", "*.jpeg", "*.png", "*.gif", "*.bmp"),
            new FileChooser.ExtensionFilter("Todos os Arquivos", "*.*")
        );
        
        File arquivo = fileChooser.showOpenDialog(txtImagemUrl.getScene().getWindow());
        
        if (arquivo != null) {
            String caminhoArquivo = arquivo.toURI().toString();
            txtImagemUrl.setText(caminhoArquivo);
        }
    }

    private void voltarParaTelaPrincipal() {
        if (stage != null) {
            stage.close();
        } else {
            try {
                App.setRoot("telaPrincipal");
            } catch (IOException e) {
                mostrarAlertaErro("Erro", "Não foi possível voltar para a tela principal.");
            }
        }
    }

    private Integer parseInteger(String text, String nomeCampo) throws ValidacaoException {
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            throw new ValidacaoException("O campo '" + nomeCampo + "' deve conter um número inteiro válido.");
        }
    }

    private Double parseDouble(String text, String nomeCampo) throws ValidacaoException {
        try {
            return Double.parseDouble(text.trim());
        } catch (NumberFormatException e) {
            throw new ValidacaoException("O campo '" + nomeCampo + "' deve conter um número válido.");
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
