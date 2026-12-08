/*
 * Java na prática — Volume 2
 * Capítulo 12 — DAO e MVC: um cadastro completo com JavaFX
 * Seção 12.6 — As telas
 * No livro: arquivo UsuarioFormController.java
 */
package exemplo01;

import java.util.Map;
import java.util.Optional;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleGroup;
import javafx.stage.Stage;

public class UsuarioFormController {

    @FXML private TextField nome;
    @FXML private TextField login;
    @FXML private PasswordField senha;
    @FXML private ToggleGroup grupoSexo;
    @FXML private ToggleGroup grupoEstadoCivil;
    @FXML private RadioButton feminino;
    @FXML private RadioButton masculino;
    @FXML private RadioButton solteiro;
    @FXML private RadioButton casado;
    @FXML private RadioButton divorciado;
    @FXML private RadioButton viuvo;
    @FXML private ComboBox<String> cidade;
    @FXML private Label aviso;

    private final UsuarioDAO dao = new UsuarioDAO();
    private Usuario original;
    private Usuario resultado;
    private Map<Toggle, Sexo> sexos;
    private Map<Toggle, EstadoCivil> estados;

    @FXML
    private void initialize() {
        cidade.getItems().addAll("Belém", "Castanhal", "Fortaleza", "João Pessoa", "Mãe do Rio",
                "Natal", "Recife", "Salvador", "Santa Maria");
        sexos = Map.of(feminino, Sexo.FEMININO, masculino, Sexo.MASCULINO);
        estados = Map.of(solteiro, EstadoCivil.SOLTEIRO, casado, EstadoCivil.CASADO,
                divorciado, EstadoCivil.DIVORCIADO, viuvo, EstadoCivil.VIUVO);
    }

    public void iniciar(Usuario u) {
        original = u;
        if (u == null) {
            senha.setPromptText("Mínimo de 6 caracteres");
            return;
        }
        nome.setText(u.nome());
        login.setText(u.login());
        senha.setPromptText("Deixe em branco para manter");
        sexos.forEach((botao, s) -> botao.setSelected(s == u.sexo()));
        estados.forEach((botao, e) -> botao.setSelected(e == u.estadoCivil()));
        cidade.setValue(u.cidade());
    }

    public Optional<Usuario> getResultado() {
        return Optional.ofNullable(resultado);
    }

    @FXML
    private void salvar() {
        try {
            int id = original == null ? 0 : original.id();
            Usuario u = new Usuario(id, nome.getText(), login.getText().strip().toLowerCase(),
                    sexos.get(grupoSexo.getSelectedToggle()),
                    estados.get(grupoEstadoCivil.getSelectedToggle()),
                    cidade.getValue());
            if (original == null) {
                resultado = dao.incluir(u, senha.getText());
            } else {
                if (!senha.getText().isEmpty()) {
                    Senhas.validar(senha.getText());
                }
                dao.alterar(u);
                if (!senha.getText().isEmpty()) {
                    dao.alterarSenha(id, senha.getText());
                }
                resultado = u;
            }
            fechar();
        } catch (IllegalArgumentException | DAOException e) {
            aviso.setText(e.getMessage());
        }
    }

    @FXML
    private void cancelar() {
        fechar();
    }

    private void fechar() {
        ((Stage) nome.getScene().getWindow()).close();
    }
}
