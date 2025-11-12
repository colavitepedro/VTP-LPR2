package com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.controller;

import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.App;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.exception.RegraNegocioException;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.factory.Relatorio;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.factory.RelatorioFactory;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.factory.SessaoUsuario;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.model.*;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.service.CatalogoService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class PrincipalController {
    
    @FXML
    private Label lblUsuario;
    
    @FXML
    private TableView<ItemCatalogo> tableItens;
    
    @FXML
    private TableColumn<ItemCatalogo, String> colTitulo;
    
    @FXML
    private TableColumn<ItemCatalogo, String> colTipo;
    
    @FXML
    private TableColumn<ItemCatalogo, String> colGenero;
    
    @FXML
    private TableColumn<ItemCatalogo, Integer> colAno;
    
    @FXML
    private TableColumn<ItemCatalogo, String> colStatus;
    
    @FXML
    private TableColumn<ItemCatalogo, Double> colAvaliacao;
    
    @FXML
    private TableColumn<ItemCatalogo, String> colProgresso;
    
    @FXML
    private TableColumn<ItemCatalogo, String> colObservacoes;
    
    @FXML
    private TextField txtBusca;
    
    @FXML
    private ToggleButton btnVisualizacaoLista;
    
    @FXML
    private ToggleButton btnVisualizacaoGrade;
    
    @FXML
    private ScrollPane scrollGrade;
    
    @FXML
    private TilePane tilePane;
    
    @FXML
    private Label lblTotalItens;
    
    @FXML
    private Label lblFilmes;
    
    @FXML
    private Label lblSeries;
    
    @FXML
    private Label lblLivros;
    
    @FXML
    private ComboBox<String> comboFiltroTipo;
    
    private CatalogoService catalogoService;
    private ObservableList<ItemCatalogo> itensObservable;

    public PrincipalController() {
        this.catalogoService = new CatalogoService();
        this.itensObservable = FXCollections.observableArrayList();
    }

    @FXML
    private void initialize() {
        configurarTabela();
        configurarFiltros();
        carregarDadosUsuario();
        atualizarTabela();
    }
    
    public void refresh() {
        atualizarTabela();
    }

    private void configurarTabela() {
        colTitulo.setCellValueFactory(new PropertyValueFactory<>("titulo"));
        colTipo.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(cellData.getValue().getTipoItem()));
        colGenero.setCellValueFactory(new PropertyValueFactory<>("genero"));
        colAno.setCellValueFactory(new PropertyValueFactory<>("anoLancamento"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colAvaliacao.setCellValueFactory(new PropertyValueFactory<>("avaliacao"));
        colProgresso.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(cellData.getValue().getProgresso()));
        colObservacoes.setCellValueFactory(new PropertyValueFactory<>("observacoes"));
        
        tableItens.setItems(itensObservable);
    }
    
    private void configurarFiltros() {
        comboFiltroTipo.getItems().addAll("Todos", "Filme", "Série", "Livro");
        comboFiltroTipo.setValue("Todos");
    }

    private void carregarDadosUsuario() {
        Usuario usuario = SessaoUsuario.getInstancia().getUsuarioLogado();
        if (usuario != null) {
            lblUsuario.setText("Bem-vindo, " + usuario.getNome() + "!");
        }
    }

    private void atualizarTabela() {
        try {
            List<ItemCatalogo> itens = catalogoService.listarTodos();
            itensObservable.clear();
            itensObservable.addAll(itens);
            
            tableItens.refresh();
            
            atualizarEstatisticas();
        } catch (RegraNegocioException e) {
            mostrarAlertaErro("Erro", e.getMessage());
        }
    }

    @FXML
    private void handleAdicionarItem() {
        try {
            App.setRoot("telaCadastroItem");
        } catch (IOException e) {
            mostrarAlertaErro("Erro de Navegação", "Não foi possível abrir a tela de cadastro.");
        }
    }
    
    @FXML
    private void handleAdicionarFilme() {
        abrirPopup("telaAdicionarFilme.fxml", "Adicionar Filme", 550, 700);
    }
    
    @FXML
    private void handleAdicionarSerie() {
        abrirPopup("telaAdicionarSerie.fxml", "Adicionar Série", 550, 700);
    }
    
    @FXML
    private void handleAdicionarLivro() {
        abrirPopup("telaAdicionarLivro.fxml", "Adicionar Livro", 550, 700);
    }
    
    private void abrirPopup(String fxmlFile, String titulo, double largura, double altura) {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource(fxmlFile));
            Parent root = loader.load();
            
            Stage popupStage = new Stage();
            popupStage.initModality(Modality.APPLICATION_MODAL);
            popupStage.initOwner(tableItens.getScene().getWindow());
            popupStage.setTitle(titulo);
            popupStage.setResizable(true);
            
            Scene scene = new Scene(root, largura, altura);
            popupStage.setScene(scene);
            
            Object controller = loader.getController();
            if (controller instanceof AdicionarFilmeController) {
                ((AdicionarFilmeController) controller).setStage(popupStage);
                ((AdicionarFilmeController) controller).setOnSalvoCallback(this::atualizarTabela);
            } else if (controller instanceof AdicionarSerieController) {
                ((AdicionarSerieController) controller).setStage(popupStage);
                ((AdicionarSerieController) controller).setOnSalvoCallback(this::atualizarTabela);
            } else if (controller instanceof AdicionarLivroController) {
                ((AdicionarLivroController) controller).setStage(popupStage);
                ((AdicionarLivroController) controller).setOnSalvoCallback(this::atualizarTabela);
            }
            
            popupStage.showAndWait();
            
        } catch (IOException e) {
            mostrarAlertaErro("Erro de Navegação", "Não foi possível abrir a tela: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void handleEditarItem() {
        ItemCatalogo itemSelecionado = tableItens.getSelectionModel().getSelectedItem();
        
        if (itemSelecionado == null) {
            mostrarAlertaErro("Seleção Necessária", "Selecione um item para editar.");
            return;
        }
        
        SessaoUsuario.getInstancia().setItemEmEdicao(itemSelecionado);
        
        abrirPopupEditar("telaEditarItem.fxml", "Editar Item", 550, 700);
    }
    
    private void abrirPopupEditar(String fxmlFile, String titulo, double largura, double altura) {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource(fxmlFile));
            Parent root = loader.load();
            
            Stage popupStage = new Stage();
            popupStage.initModality(Modality.APPLICATION_MODAL);
            popupStage.initOwner(tableItens.getScene().getWindow());
            popupStage.setTitle(titulo);
            popupStage.setResizable(true);
            
            Scene scene = new Scene(root, largura, altura);
            popupStage.setScene(scene);
            
            Object controller = loader.getController();
            if (controller instanceof EditarItemController) {
                ((EditarItemController) controller).setStage(popupStage);
                ((EditarItemController) controller).setOnSalvoCallback(this::atualizarTabela);
            }
            
            popupStage.showAndWait();
            
        } catch (IOException e) {
            mostrarAlertaErro("Erro de Navegação", "Não foi possível abrir a tela de edição: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void handleRemoverItem() {
        ItemCatalogo itemSelecionado = tableItens.getSelectionModel().getSelectedItem();
        
        if (itemSelecionado == null) {
            mostrarAlertaErro("Seleção Necessária", "Selecione um item para remover.");
            return;
        }
        
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmar Remoção");
        alert.setHeaderText("Deseja realmente remover este item?");
        alert.setContentText(itemSelecionado.getTitulo());
        
        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            try {
                catalogoService.removerItem(itemSelecionado.getId());
                mostrarAlertaSucesso("Item removido com sucesso!");
                atualizarTabela();
            } catch (RegraNegocioException e) {
                mostrarAlertaErro("Erro", e.getMessage());
            }
        }
    }

    @FXML
    private void handleBuscar() {
        try {
            String termoBusca = txtBusca.getText();
            
            if (termoBusca.isEmpty()) {
                atualizarTabela();
                return;
            }
            
            List<ItemCatalogo> resultados = catalogoService.buscarPorTitulo(termoBusca);
            itensObservable.clear();
            itensObservable.addAll(resultados);
            lblTotalItens.setText("Encontrados: " + resultados.size());
            
        } catch (RegraNegocioException e) {
            mostrarAlertaErro("Erro", e.getMessage());
        }
    }
    
    @FXML
    private void handleFiltrarPorTipo() {
        try {
            String tipoSelecionado = comboFiltroTipo.getValue();
            
            if (tipoSelecionado == null || tipoSelecionado.equals("Todos")) {
                atualizarTabela();
                return;
            }
            
            List<ItemCatalogo> itens = catalogoService.listarTodos();
            List<ItemCatalogo> itensFiltrados = itens.stream()
                .filter(item -> item.getTipoItem().equalsIgnoreCase(tipoSelecionado))
                .toList();
            
            itensObservable.clear();
            itensObservable.addAll(itensFiltrados);
            
            if (btnVisualizacaoGrade.isSelected()) {
                atualizarGrade();
            }
            
            atualizarEstatisticas();
            
        } catch (RegraNegocioException e) {
            mostrarAlertaErro("Erro", e.getMessage());
        }
    }

    @FXML
    private void handleModoLista() {
        btnVisualizacaoLista.setSelected(true);
        btnVisualizacaoGrade.setSelected(false);
        
        tableItens.setVisible(true);
        tableItens.setManaged(true);
        scrollGrade.setVisible(false);
        scrollGrade.setManaged(false);
    }

    @FXML
    private void handleModoGrade() {
        btnVisualizacaoLista.setSelected(false);
        btnVisualizacaoGrade.setSelected(true);
        
        tableItens.setVisible(false);
        tableItens.setManaged(false);
        scrollGrade.setVisible(true);
        scrollGrade.setManaged(true);
        
        atualizarGrade();
    }

    private void atualizarGrade() {
        tilePane.getChildren().clear();
        
        for (ItemCatalogo item : itensObservable) {
            VBox card = criarCardItem(item);
            tilePane.getChildren().add(card);
        }
    }

    private VBox criarCardItem(ItemCatalogo item) {
        VBox card = new VBox(10);
        card.setAlignment(Pos.CENTER);
        card.setStyle("-fx-background-color: white; -fx-border-color: #BDC3C7; -fx-border-width: 1; " +
                      "-fx-background-radius: 5; -fx-border-radius: 5; -fx-padding: 10; -fx-cursor: hand;");
        card.setPrefSize(180, 280);
        
        ImageView imageView = new ImageView();
        imageView.setFitWidth(150);
        imageView.setFitHeight(200);
        imageView.setPreserveRatio(true);
        
        try {
            if (item.getImagemUrl() != null && !item.getImagemUrl().isEmpty()) {
                Image image = new Image(item.getImagemUrl(), true);
                imageView.setImage(image);
            } else {
                String imagemPadrao = obterImagemPadrao(item);
                Image image = new Image(imagemPadrao, true);
                imageView.setImage(image);
            }
        } catch (Exception e) {
            try {
                String imagemPadrao = obterImagemPadrao(item);
                Image image = new Image(imagemPadrao, true);
                imageView.setImage(image);
            } catch (Exception ex) {
            }
        }
        
        Label lblTitulo = new Label(item.getTitulo());
        lblTitulo.setStyle("-fx-font-weight: bold; -fx-font-size: 12; -fx-text-fill: #2C3E50;");
        lblTitulo.setWrapText(true);
        lblTitulo.setMaxWidth(150);
        lblTitulo.setAlignment(Pos.CENTER);
        
        Label lblInfo = new Label(item.getTipoItem() + " (" + item.getAnoLancamento() + ")");
        lblInfo.setStyle("-fx-font-size: 10; -fx-text-fill: #7F8C8D;");
        
        card.getChildren().addAll(imageView, lblTitulo, lblInfo);
        
        card.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                SessaoUsuario.getInstancia().setItemEmEdicao(item);
                try {
                    App.setRoot("telaEditarItem");
                } catch (IOException e) {
                    mostrarAlertaErro("Erro", "Não foi possível abrir a tela de edição.");
                }
            }
        });
        
        return card;
    }

    private String obterImagemPadrao(ItemCatalogo item) {
        if (item instanceof Filme) {
            return "https://via.placeholder.com/150x200/3498DB/FFFFFF?text=Filme";
        } else if (item instanceof Serie) {
            return "https://via.placeholder.com/150x200/E74C3C/FFFFFF?text=S%C3%A9rie";
        } else if (item instanceof Livro) {
            return "https://via.placeholder.com/150x200/2ECC71/FFFFFF?text=Livro";
        }
        return "https://via.placeholder.com/150x200/95A5A6/FFFFFF?text=Item";
    }

    @FXML
    private void handleGerarRelatorio() {
        try {
            ChoiceDialog<String> dialog = new ChoiceDialog<>("POR_TIPO", 
                "POR_TIPO", "POR_GENERO", "POR_STATUS");
            dialog.setTitle("Gerar Relatório");
            dialog.setHeaderText("Selecione o tipo de relatório");
            dialog.setContentText("Tipo:");
            
            Optional<String> result = dialog.showAndWait();
            if (result.isPresent()) {
                Relatorio relatorio = RelatorioFactory.criarRelatorio(result.get());
                List<ItemCatalogo> itens = catalogoService.listarTodos();
                String conteudoRelatorio = relatorio.gerarRelatorio(itens);
                
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Relatório");
                alert.setHeaderText(relatorio.getTipoRelatorio());
                
                TextArea textArea = new TextArea(conteudoRelatorio);
                textArea.setEditable(false);
                textArea.setWrapText(true);
                alert.getDialogPane().setContent(textArea);
                alert.showAndWait();
            }
            
        } catch (RegraNegocioException e) {
            mostrarAlertaErro("Erro", e.getMessage());
        }
    }

    @FXML
    private void handleLogout() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmar Logout");
        alert.setHeaderText("Deseja realmente sair?");
        
        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            SessaoUsuario.getInstancia().limparSessao();
            try {
                App.setRoot("telaLogin");
            } catch (IOException e) {
                mostrarAlertaErro("Erro", "Erro ao retornar para tela de login.");
            }
        }
    }

    private void atualizarEstatisticas() {
        try {
            Map<String, Integer> stats = catalogoService.calcularEstatisticas();
            lblTotalItens.setText(String.format("Total: %d | Filmes: %d | Séries: %d | Livros: %d", 
                stats.get("total"), stats.get("filmes"), stats.get("series"), stats.get("livros")));
        } catch (RegraNegocioException e) {
            lblTotalItens.setText("Erro ao carregar estatísticas");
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
