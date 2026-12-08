/*
 * Java na prática — Volume 2
 * Capítulo 9 — Diálogos, várias janelas, tabelas e estilos
 * Seção 9.6 — Exemplo completo: controle de estoque
 * No livro: arquivo EstoqueController.java
 */
package exemplo03;

import java.util.Optional;
import javafx.application.Platform;
import javafx.beans.binding.Bindings;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class EstoqueController {

    @FXML private TableView<Produto> tabela;
    @FXML private TableColumn<Produto, String> colCodigo;
    @FXML private TableColumn<Produto, String> colNome;
    @FXML private TableColumn<Produto, Integer> colQuantidade;
    @FXML private TableColumn<Produto, Double> colPreco;
    @FXML private TableColumn<Produto, Double> colTotal;
    @FXML private Label status;
    @FXML private Button botaoEditar;
    @FXML private Button botaoExcluir;

    private final Estoque estoque = new Estoque();

    @FXML
    private void initialize() {
        colCodigo.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().codigo()));
        colNome.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().nome()));
        colQuantidade.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().quantidade()));
        colPreco.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().preco()));
        colTotal.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().valorTotal()));
        colPreco.setCellFactory(c -> new CelulaDeDinheiro());
        colTotal.setCellFactory(c -> new CelulaDeDinheiro());

        estoque.incluir(new Produto("CF001", "Café torrado 500 g", 40, 18.50));
        estoque.incluir(new Produto("AR002", "Arroz tipo 1, 5 kg", 25, 27.90));
        estoque.incluir(new Produto("AC003", "Açúcar cristal 1 kg", 0, 5.20));
        tabela.setItems(estoque.getProdutos());

        var nenhumSelecionado = tabela.getSelectionModel().selectedItemProperty().isNull();
        botaoEditar.disableProperty().bind(nenhumSelecionado);
        botaoExcluir.disableProperty().bind(nenhumSelecionado);
        status.textProperty().bind(Bindings.createStringBinding(
                () -> "%d produto(s) — valor em estoque: R$ %,.2f".formatted(
                        estoque.getProdutos().size(), estoque.valorTotal()),
                estoque.getProdutos()));
    }

    @FXML
    private void novo() {
        abrirFormulario(null).ifPresent(p -> {
            try {
                estoque.incluir(p);
                tabela.getSelectionModel().select(p);
            } catch (IllegalArgumentException e) {
                alertar(Alert.AlertType.ERROR, e.getMessage());
            }
        });
    }

    @FXML
    private void editar() {
        Produto selecionado = tabela.getSelectionModel().getSelectedItem();
        if (selecionado == null) {
            alertar(Alert.AlertType.INFORMATION, "Selecione um produto na tabela.");
            return;
        }
        abrirFormulario(selecionado).ifPresent(p -> {
            estoque.substituir(selecionado, p);
            tabela.getSelectionModel().select(p);
        });
    }

    @FXML
    private void excluir() {
        Produto p = tabela.getSelectionModel().getSelectedItem();
        if (p == null) {
            return;
        }
        Alert pergunta = new Alert(Alert.AlertType.CONFIRMATION,
                "Excluir o produto " + p.nome() + "?", ButtonType.YES, ButtonType.NO);
        pergunta.initOwner(janela());
        pergunta.setHeaderText(null);
        pergunta.showAndWait()
                .filter(botao -> botao == ButtonType.YES)
                .ifPresent(botao -> estoque.excluir(p));
    }

    @FXML
    private void sair() {
        Platform.exit();
    }

    private Optional<Produto> abrirFormulario(Produto produto) {
        try {
            FXMLLoader carregador = new FXMLLoader(getClass().getResource("ProdutoForm.fxml"));
            Scene cena = new Scene(carregador.load());
            ProdutoFormController form = carregador.getController();
            if (produto != null) {
                form.editar(produto);
            }
            Stage janela = new Stage();
            janela.initOwner(janela());
            janela.initModality(Modality.WINDOW_MODAL);
            janela.setTitle(produto == null ? "Novo produto" : "Editar produto");
            janela.setScene(cena);
            janela.showAndWait();
            return form.getResultado();
        } catch (java.io.IOException e) {
            alertar(Alert.AlertType.ERROR, "Não foi possível abrir o formulário: " + e.getMessage());
            return Optional.empty();
        }
    }

    private void alertar(Alert.AlertType tipo, String mensagem) {
        Alert alerta = new Alert(tipo, mensagem);
        alerta.initOwner(janela());
        alerta.setHeaderText(null);
        alerta.showAndWait();
    }

    private Stage janela() {
        return (Stage) tabela.getScene().getWindow();
    }

    private static class CelulaDeDinheiro extends TableCell<Produto, Double> {
        @Override
        protected void updateItem(Double valor, boolean vazia) {
            super.updateItem(valor, vazia);
            setText(vazia || valor == null ? null : "R$ %,.2f".formatted(valor));
        }
    }
}
