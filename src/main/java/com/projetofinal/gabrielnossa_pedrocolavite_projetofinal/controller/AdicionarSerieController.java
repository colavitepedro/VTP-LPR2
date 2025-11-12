package com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.controller;

import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.App;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.exception.RegraNegocioException;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.exception.ValidacaoException;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.model.Serie;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.service.CatalogoService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;

public class AdicionarSerieController {
    
    @FXML
    private TextField txtTitulo;
    
    @FXML
    private ComboBox<String> comboGenero;
    
    @FXML
    private TextField txtAno;
    
    @FXML
    private TextField txtPlataforma;
    
    @FXML
    private TextField txtTemporadas;
    
    @FXML
    private TextField txtEpisodiosTotais;
    
    @FXML
    private TextField txtEpisodiosAssistidos;
    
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

    public AdicionarSerieController() {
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
            "Ação",
            "Animação",
            "Aventura",
            "Comédia",
            "Comédia Romântica",
            "Documentário",
            "Drama",
            "Fantasia",
            "Ficção Científica",
            "Investigação",
            "K-Drama",
            "Musical",
            "Policial",
            "Reality Show",
            "Romance",
            "Suspense",
            "Terror",
            "Thriller"
        ));
    }

    private void configurarComboStatus() {
        comboStatus.setItems(FXCollections.observableArrayList(
            "Quero Assistir", "Assistindo", "Assistido", "Abandonado"
        ));
        comboStatus.setValue("Quero Assistir");
    }

    @FXML
    private void handleSalvar() {
        try {
            Serie serie = new Serie();
            
            serie.setTitulo(txtTitulo.getText());
            serie.setGenero(comboGenero.getValue());
            serie.setAnoLancamento(parseInteger(txtAno.getText(), "Ano de Lançamento"));
            serie.setStatus(comboStatus.getValue());
            
            String plataformaText = txtPlataforma.getText();
            if (!plataformaText.isEmpty()) {
                serie.setPlataforma(plataformaText);
            }
            
            String temporadasText = txtTemporadas.getText();
            if (!temporadasText.isEmpty()) {
                serie.setNumeroTemporadas(parseInteger(temporadasText, "Número de Temporadas"));
            }
            
            String episodiosTotaisText = txtEpisodiosTotais.getText();
            if (!episodiosTotaisText.isEmpty()) {
                serie.setEpisodiosTotais(parseInteger(episodiosTotaisText, "Episódios Totais"));
            }
            
            String episodiosAssistidosText = txtEpisodiosAssistidos.getText();
            if (!episodiosAssistidosText.isEmpty()) {
                serie.setEpisodiosAssistidos(parseInteger(episodiosAssistidosText, "Episódios Assistidos"));
            }
            
            String avaliacaoText = txtAvaliacao.getText();
            if (!avaliacaoText.isEmpty()) {
                serie.setAvaliacao(parseDouble(avaliacaoText, "Avaliação"));
            }
            
            String observacoesText = txtObservacoes.getText();
            if (!observacoesText.isEmpty()) {
                serie.setObservacoes(observacoesText);
            }
            
            String imagemUrlText = txtImagemUrl.getText();
            if (!imagemUrlText.isEmpty()) {
                serie.setImagemUrl(imagemUrlText);
            }
            
            catalogoService.adicionarItem(serie);
            
            mostrarAlertaSucesso("Série adicionada com sucesso!");
            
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
