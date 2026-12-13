/*
 * Java na prática — Volume 2
 * Capítulo 10 — JavaFX e o Scene Builder
 * Gabarito — Questão 4
 * No livro: arquivo InscricaoController.java
 */
package questao4;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;

public class InscricaoController {

    @FXML
    private TextField campoNome;
    @FXML
    private ComboBox<String> comboCurso;
    @FXML
    private ToggleGroup grupoTurno;
    @FXML
    private Label rotuloResumo;

    @FXML
    private void initialize() {
        comboCurso.getItems().addAll("Informática", "Administração", "Enfermagem", "Logística");
        comboCurso.getSelectionModel().selectFirst();
    }

    @FXML
    private void inscrever() {
        String nome = campoNome.getText().strip();
        if (nome.isEmpty()) {
            rotuloResumo.setText("Digite o nome do aluno.");
            return;
        }
        RadioButton turno = (RadioButton) grupoTurno.getSelectedToggle();
        rotuloResumo.setText("%s, inscrição feita no curso de %s, turno da %s.".formatted(
                nome, comboCurso.getValue(), turno.getText().toLowerCase()));
    }
}
