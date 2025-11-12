package com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.controller;

import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.App;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.exception.RegraNegocioException;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.exception.ValidacaoException;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.factory.SessaoUsuario;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.model.*;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.service.CatalogoService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;

public class EditarItemController {
    
    @FXML
    private Label lblTipoItem;
    
    @FXML
    private TextField txtTitulo;
    
    @FXML
    private ComboBox<String> comboGenero;
    
    @FXML
    private TextField txtAno;
    
    @FXML
    private TextField txtAvaliacao;
    
    @FXML
    private ComboBox<String> comboStatus;
    
    @FXML
    private TextArea txtObservacoes;
    
    @FXML
    private TextField txtImagemUrl;
    
    @FXML
    private VBox camposFilme;
    
    @FXML
    private TextField txtDiretor;
    
    @FXML
    private TextField txtDuracao;
    
    @FXML
    private CheckBox chkAssistido;
    
    @FXML
    private VBox camposSerie;
    
    @FXML
    private TextField txtPlataforma;
    
    @FXML
    private TextField txtTemporadas;
    
    @FXML
    private TextField txtEpisodiosTotais;
    
    @FXML
    private TextField txtEpisodiosAssistidos;
    
    @FXML
    private VBox camposLivro;
    
    @FXML
    private TextField txtAutor;
    
    @FXML
    private TextField txtEditora;
    
    @FXML
    private TextField txtIsbn;
    
    @FXML
    private TextField txtNumeroPaginas;
    
    @FXML
    private TextField txtPaginasLidas;
    
    private CatalogoService catalogoService;
    private ItemCatalogo itemEmEdicao;
    private Stage stage;
    private Runnable onSalvoCallback;

    public EditarItemController() {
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
        carregarDadosItem();
    }

    private void configurarComboStatus(ItemCatalogo item) {
        if (item instanceof Livro) {
            comboStatus.setItems(FXCollections.observableArrayList(
                "Quero Ler", "Lendo", "Lido", "Abandonado"
            ));
        } else if (item instanceof Filme || item instanceof Serie) {
            comboStatus.setItems(FXCollections.observableArrayList(
                "Quero Assistir", "Assistindo", "Assistido", "Abandonado"
            ));
        }
    }

    private void configurarComboGenero(ItemCatalogo item) {
        if (item instanceof Filme) {
            comboGenero.setItems(FXCollections.observableArrayList(
                "Ação", "Animação", "Aventura", "Comédia", "Comédia Romântica",
                "Documentário", "Drama", "Fantasia", "Ficção Científica", "Guerra",
                "Musical", "Policial", "Romance", "Suspense", "Terror", "Western"
            ));
        } else if (item instanceof Serie) {
            comboGenero.setItems(FXCollections.observableArrayList(
                "Ação", "Animação", "Aventura", "Comédia", "Comédia Romântica",
                "Documentário", "Drama", "Fantasia", "Ficção Científica", "Investigação",
                "K-Drama", "Musical", "Policial", "Reality Show", "Romance", "Suspense",
                "Terror", "Thriller"
            ));
        } else if (item instanceof Livro) {
            comboGenero.setItems(FXCollections.observableArrayList(
                "Autoajuda", "Aventura", "Biografia", "Ciência", "Clássico", "Crônica",
                "Distopia", "Fantasia", "Ficção", "Ficção Científica", "História", "Horror",
                "Infantil", "Literatura Brasileira", "Literatura Estrangeira", "Mistério",
                "Não-ficção", "Poesia", "Policial", "Romance", "Suspense", "Terror", "Thriller"
            ));
        }
    }

    private void carregarDadosItem() {
        itemEmEdicao = SessaoUsuario.getInstancia().getItemEmEdicao();
        
        if (itemEmEdicao == null) {
            mostrarAlertaErro("Erro", "Nenhum item selecionado para edição.");
            voltarParaTelaPrincipal();
            return;
        }
        
        configurarComboStatus(itemEmEdicao);
        configurarComboGenero(itemEmEdicao);
        
        lblTipoItem.setText(itemEmEdicao.getTipoItem());
        txtTitulo.setText(itemEmEdicao.getTitulo());
        comboGenero.setValue(itemEmEdicao.getGenero());
        txtAno.setText(itemEmEdicao.getAnoLancamento() != null ? itemEmEdicao.getAnoLancamento().toString() : "");
        txtAvaliacao.setText(itemEmEdicao.getAvaliacao() != null ? itemEmEdicao.getAvaliacao().toString() : "");
        comboStatus.setValue(itemEmEdicao.getStatus());
        txtObservacoes.setText(itemEmEdicao.getObservacoes());
        txtImagemUrl.setText(itemEmEdicao.getImagemUrl() != null ? itemEmEdicao.getImagemUrl() : "");
        
        if (itemEmEdicao instanceof Filme) {
            carregarDadosFilme((Filme) itemEmEdicao);
        } else if (itemEmEdicao instanceof Serie) {
            carregarDadosSerie((Serie) itemEmEdicao);
        } else if (itemEmEdicao instanceof Livro) {
            carregarDadosLivro((Livro) itemEmEdicao);
        }
    }

    private void carregarDadosFilme(Filme filme) {
        camposFilme.setVisible(true);
        camposFilme.setManaged(true);
        
        txtDiretor.setText(filme.getDiretor());
        txtDuracao.setText(filme.getDuracaoMinutos() != null ? filme.getDuracaoMinutos().toString() : "");
        chkAssistido.setSelected(filme.getAssistido() != null && filme.getAssistido());
    }

    private void carregarDadosSerie(Serie serie) {
        camposSerie.setVisible(true);
        camposSerie.setManaged(true);
        
        txtPlataforma.setText(serie.getPlataforma());
        txtTemporadas.setText(serie.getNumeroTemporadas() != null ? serie.getNumeroTemporadas().toString() : "");
        txtEpisodiosTotais.setText(serie.getEpisodiosTotais() != null ? serie.getEpisodiosTotais().toString() : "");
        txtEpisodiosAssistidos.setText(serie.getEpisodiosAssistidos() != null ? serie.getEpisodiosAssistidos().toString() : "");
    }

    private void carregarDadosLivro(Livro livro) {
        camposLivro.setVisible(true);
        camposLivro.setManaged(true);
        
        txtAutor.setText(livro.getAutor());
        txtEditora.setText(livro.getEditora());
        txtIsbn.setText(livro.getIsbn());
        txtNumeroPaginas.setText(livro.getNumeroPaginas() != null ? livro.getNumeroPaginas().toString() : "");
        txtPaginasLidas.setText(livro.getPaginasLidas() != null ? livro.getPaginasLidas().toString() : "");
    }

    @FXML
    private void handleSalvar() {
        try {
            if (itemEmEdicao.getId() == null) {
                mostrarAlertaErro("Erro", "Item sem ID definido. Não é possível atualizar.");
                return;
            }
            
            System.out.println("Salvando item com ID: " + itemEmEdicao.getId());
            
            itemEmEdicao.setTitulo(txtTitulo.getText());
            itemEmEdicao.setGenero(comboGenero.getValue());
            itemEmEdicao.setAnoLancamento(parseInteger(txtAno.getText(), "Ano de Lançamento"));
            
            String avaliacaoText = txtAvaliacao.getText();
            if (!avaliacaoText.isEmpty()) {
                itemEmEdicao.setAvaliacao(parseDouble(avaliacaoText, "Avaliação"));
            }
            
            itemEmEdicao.setStatus(comboStatus.getValue());
            itemEmEdicao.setObservacoes(txtObservacoes.getText());
            itemEmEdicao.setImagemUrl(txtImagemUrl.getText());
            
            if (itemEmEdicao instanceof Filme) {
                atualizarFilme((Filme) itemEmEdicao);
            } else if (itemEmEdicao instanceof Serie) {
                atualizarSerie((Serie) itemEmEdicao);
            } else if (itemEmEdicao instanceof Livro) {
                atualizarLivro((Livro) itemEmEdicao);
            }
            
            catalogoService.atualizarItem(itemEmEdicao);
            
            mostrarAlertaSucesso("Item atualizado com sucesso!");
            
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

    private void atualizarFilme(Filme filme) throws ValidacaoException {
        filme.setDiretor(txtDiretor.getText());
        
        String duracaoText = txtDuracao.getText();
        if (!duracaoText.isEmpty()) {
            filme.setDuracaoMinutos(parseInteger(duracaoText, "Duração"));
        }
        
        filme.setAssistido(chkAssistido.isSelected());
    }

    private void atualizarSerie(Serie serie) throws ValidacaoException {
        serie.setPlataforma(txtPlataforma.getText());
        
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
    }

    private void atualizarLivro(Livro livro) throws ValidacaoException {
        livro.setAutor(txtAutor.getText());
        livro.setEditora(txtEditora.getText());
        livro.setIsbn(txtIsbn.getText());
        
        String numeroPaginasText = txtNumeroPaginas.getText();
        if (!numeroPaginasText.isEmpty()) {
            livro.setNumeroPaginas(parseInteger(numeroPaginasText, "Número de Páginas"));
        }
        
        String paginasLidasText = txtPaginasLidas.getText();
        if (!paginasLidasText.isEmpty()) {
            livro.setPaginasLidas(parseInteger(paginasLidasText, "Páginas Lidas"));
        }
    }

    @FXML
    private void handleCancelar() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Cancelar Edição");
        alert.setHeaderText("Deseja realmente cancelar?");
        alert.setContentText("As alterações não serão salvas.");
        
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
        SessaoUsuario.getInstancia().setItemEmEdicao(null);
        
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
