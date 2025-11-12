package com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.controller;             );
        comboStatus.setValue("Planejado");
        
        comboTipo.setOnAction(event -> configurarVisibilidadeCampos());
    }

    private void configurarVisibilidadeCampos() {    comboStatus.setValue("Planejado");
        
        comboTipo.setOnAction(event -> configurarVisibilidadeCampos());
    }

    private void configurarVisibilidadeCampos() {om.projetofinal.gabrielnossa_pedrocolavite_projetofinal.App;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.exception.RegraNegocioException;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.model.*;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.service.CatalogoService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;

public class CadastroItemController {
    
    @FXML
    private ComboBox<String> comboTipo;
    
    @FXML
    private TextField txtTitulo;
    
    @FXML
    private TextField txtGenero;
    
    @FXML
    private TextField txtAnoLancamento;
    
    @FXML
    private ComboBox<String> comboStatus;
    
    @FXML
    private TextField txtAvaliacao;
    
    @FXML
    private TextArea txtObservacoes;
    
    @FXML
    private TextField txtDuracao;
    
    @FXML
    private TextField txtDiretor;
    
    @FXML
    private TextField txtTemporadas;
    
    @FXML
    private TextField txtEpisodiosTotais;
    
    @FXML
    private TextField txtPlataforma;
    
    @FXML
    private TextField txtAutor;
    
    @FXML
    private TextField txtNumeroPaginas;
    
    @FXML
    private TextField txtEditora;
    
    private CatalogoService catalogoService;

    public CadastroItemController() {
        this.catalogoService = new CatalogoService();
    }

    @FXML
    private void initialize() {
        configurarComboBoxes();
        configurarVisibilidadeCampos();
    }

    private void configurarComboBoxes() {
        comboTipo.setItems(FXCollections.observableArrayList("Filme", "Série", "Livro"));
        comboTipo.setValue("Filme");
        
        comboStatus.setItems(FXCollections.observableArrayList(
            "Planejado", "Assistindo", "Completo", "Abandonado"
        ));
        comboStatus.setValue("Planejado");
        
        // Listener para mostrar/ocultar campos baseado no tipo
        comboTipo.setOnAction(event -> configurarVisibilidadeCampos());
    }

    /**
     * Configura a visibilidade dos campos específicos de cada tipo.
     */
    private void configurarVisibilidadeCampos() {
        String tipo = comboTipo.getValue();
        
        boolean isFilme = "Filme".equals(tipo);
        boolean isSerie = "Série".equals(tipo);
        boolean isLivro = "Livro".equals(tipo);
        
        txtDuracao.setVisible(isFilme);
        txtDiretor.setVisible(isFilme);
        txtDuracao.setManaged(isFilme);
        txtDiretor.setManaged(isFilme);
        
        txtTemporadas.setVisible(isSerie);
        txtEpisodiosTotais.setVisible(isSerie);
        txtPlataforma.setVisible(isSerie);
        txtTemporadas.setManaged(isSerie);
        txtEpisodiosTotais.setManaged(isSerie);
        txtPlataforma.setManaged(isSerie);
        
        txtAutor.setVisible(isLivro);
        txtNumeroPaginas.setVisible(isLivro);
        txtEditora.setVisible(isLivro);
        txtAutor.setManaged(isLivro);
        txtNumeroPaginas.setManaged(isLivro);
        txtEditora.setManaged(isLivro);
    }

    @FXML
    private void handleSalvar() {
        try {
            String tipo = comboTipo.getValue();
            ItemCatalogo item = null;
            
            String titulo = txtTitulo.getText();
            String genero = txtGenero.getText();
            Integer ano = Integer.parseInt(txtAnoLancamento.getText());
            String status = comboStatus.getValue();
            String observacoes = txtObservacoes.getText();
            
            Double avaliacao = null;
            if (!txtAvaliacao.getText().isEmpty()) {
                avaliacao = Double.parseDouble(txtAvaliacao.getText());
            }
            
            switch (tipo) {
                case "Filme":
                    Filme filme = new Filme();
                    filme.setTitulo(titulo);
                    filme.setGenero(genero);
                    filme.setAnoLancamento(ano);
                    filme.setDuracaoMinutos(Integer.parseInt(txtDuracao.getText()));
                    filme.setDiretor(txtDiretor.getText());
                    item = filme;
                    break;
                    
                case "Série":
                    Serie serie = new Serie();
                    serie.setTitulo(titulo);
                    serie.setGenero(genero);
                    serie.setAnoLancamento(ano);
                    serie.setNumeroTemporadas(Integer.parseInt(txtTemporadas.getText()));
                    serie.setEpisodiosTotais(Integer.parseInt(txtEpisodiosTotais.getText()));
                    serie.setPlataforma(txtPlataforma.getText());
                    item = serie;
                    break;
                    
                case "Livro":
                    Livro livro = new Livro();
                    livro.setTitulo(titulo);
                    livro.setGenero(genero);
                    livro.setAnoLancamento(ano);
                    livro.setAutor(txtAutor.getText());
                    livro.setNumeroPaginas(Integer.parseInt(txtNumeroPaginas.getText()));
                    livro.setEditora(txtEditora.getText());
                    item = livro;
                    break;
            }
            
            if (item != null) {
                item.setStatus(status);
                item.setAvaliacao(avaliacao);
                item.setObservacoes(observacoes);
                
                catalogoService.adicionarItem(item);
                
                mostrarAlertaSucesso("Item adicionado com sucesso!");
                voltarParaTelaPrincipal();
            }
            
        } catch (NumberFormatException e) {
            mostrarAlertaErro("Erro de Formato", 
                "Verifique se os campos numéricos contêm apenas números válidos.");
        } catch (RegraNegocioException e) {
            mostrarAlertaErro("Erro de Validação", e.getMessage());
        } catch (Exception e) {
            mostrarAlertaErro("Erro", "Erro ao salvar item: " + e.getMessage());
        }
    }

    @FXML
    private void handleCancelar() {
        voltarParaTelaPrincipal();
    }

    private void voltarParaTelaPrincipal() {
        try {
            App.setRoot("telaPrincipal");
        } catch (IOException e) {
            mostrarAlertaErro("Erro de Navegação", "Não foi possível voltar para a tela principal.");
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
