/*
 * Java na prática — Volume 2
 * Capítulo 12 — DAO e MVC: um cadastro completo com JavaFX
 * Seção 12.6 — As telas
 * No livro: arquivo UsuariosController.java
 */
package exemplo01;

import java.io.IOException;
import java.util.Optional;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class UsuariosController {

    @FXML private Label boasVindas;
    @FXML private TableView<Usuario> tabela;
    @FXML private TableColumn<Usuario, String> colNome;
    @FXML private TableColumn<Usuario, String> colLogin;
    @FXML private TableColumn<Usuario, Sexo> colSexo;
    @FXML private TableColumn<Usuario, EstadoCivil> colEstadoCivil;
    @FXML private TableColumn<Usuario, String> colCidade;
    @FXML private Button editar;
    @FXML private Button excluir;

    private final UsuarioDAO dao = new UsuarioDAO();
    private Usuario logado;

    @FXML
    private void initialize() {
        colNome.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().nome()));
        colLogin.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().login()));
        colSexo.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().sexo()));
        colEstadoCivil.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().estadoCivil()));
        colCidade.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().cidade()));
        var nenhum = tabela.getSelectionModel().selectedItemProperty().isNull();
        editar.disableProperty().bind(nenhum);
        excluir.disableProperty().bind(nenhum);
        tabela.setOnMouseClicked(e -> {
            if (e.getClickCount() == 2 && tabela.getSelectionModel().getSelectedItem() != null) {
                editar();
            }
        });
    }

    public void iniciar(Usuario usuario) {
        logado = usuario;
        boasVindas.setText("Olá, " + usuario.nome() + "!");
        recarregar(null);
    }

    private void recarregar(Usuario selecionar) {
        try {
            tabela.setItems(FXCollections.observableArrayList(dao.listar()));
            if (selecionar != null) {
                tabela.getItems().stream().filter(u -> u.id() == selecionar.id()).findFirst()
                        .ifPresent(u -> tabela.getSelectionModel().select(u));
            }
        } catch (DAOException e) {
            alertar(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    @FXML
    private void novo() {
        abrirFormulario(null).ifPresent(this::recarregar);
    }

    @FXML
    private void editar() {
        Usuario u = tabela.getSelectionModel().getSelectedItem();
        abrirFormulario(u).ifPresent(this::recarregar);
    }

    @FXML
    private void excluir() {
        Usuario u = tabela.getSelectionModel().getSelectedItem();
        if (u.id() == logado.id()) {
            alertar(Alert.AlertType.WARNING, "Você não pode excluir o seu próprio usuário.");
            return;
        }
        Alert pergunta = new Alert(Alert.AlertType.CONFIRMATION,
                "Excluir o usuário " + u.nome() + "?", ButtonType.YES, ButtonType.NO);
        pergunta.initOwner(janela());
        pergunta.setHeaderText(null);
        if (pergunta.showAndWait().orElse(ButtonType.NO) == ButtonType.YES) {
            try {
                dao.excluir(u.id());
                recarregar(null);
                alertar(Alert.AlertType.INFORMATION, "Usuário excluído.");
            } catch (DAOException e) {
                alertar(Alert.AlertType.ERROR, e.getMessage());
            }
        }
    }

    @FXML
    private void sair() {
        App.mostrarLogin();
    }

    private Optional<Usuario> abrirFormulario(Usuario usuario) {
        try {
            FXMLLoader carregador = new FXMLLoader(getClass().getResource("UsuarioForm.fxml"));
            Scene cena = new Scene(carregador.load());
            UsuarioFormController form = carregador.getController();
            form.iniciar(usuario);
            Stage janela = new Stage();
            janela.initOwner(janela());
            janela.initModality(Modality.WINDOW_MODAL);
            janela.setTitle(usuario == null ? "Novo usuário" : "Editar usuário");
            janela.setScene(cena);
            janela.showAndWait();
            return form.getResultado();
        } catch (IOException e) {
            alertar(Alert.AlertType.ERROR, "Não foi possível abrir o formulário.");
            return Optional.empty();
        }
    }

    private void alertar(Alert.AlertType tipo, String texto) {
        Alert alerta = new Alert(tipo, texto);
        alerta.initOwner(janela());
        alerta.setHeaderText(null);
        alerta.showAndWait();
    }

    private Stage janela() {
        return (Stage) tabela.getScene().getWindow();
    }
}
