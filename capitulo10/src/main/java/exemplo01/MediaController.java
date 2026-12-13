/*
 * Java na prática — Volume 2
 * Capítulo 10 — JavaFX e o Scene Builder
 * Seção 10.5 — O controlador e a classe principal
 * No livro: arquivo MediaController.java
 */
package exemplo01;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;

public class MediaController {

    @FXML
    private TextField campoAluno;
    @FXML
    private TextField campoNota1;
    @FXML
    private TextField campoNota2;
    @FXML
    private TextField campoNota3;
    @FXML
    private TextField campoNota4;
    @FXML
    private Label rotuloResultado;
    @FXML
    private Label rotuloSituacao;

    @FXML
    private void calcular() {
        TextField[] campos = { campoNota1, campoNota2, campoNota3, campoNota4 };
        double soma = 0;
        for (int i = 0; i < campos.length; i++) {
            double nota;
            try {
                nota = Double.parseDouble(campos[i].getText().strip().replace(',', '.'));
            } catch (NumberFormatException e) {
                mostrarErro("A nota do " + (i + 1) + "º bimestre não é um número.", campos[i]);
                return;
            }
            if (nota < 0 || nota > 10) {
                mostrarErro("A nota do " + (i + 1) + "º bimestre deve estar entre 0 e 10.", campos[i]);
                return;
            }
            soma += nota;
        }
        double media = soma / campos.length;
        String nome = campoAluno.getText().isBlank() ? "O aluno" : campoAluno.getText().strip();
        rotuloResultado.setText("%s ficou com média %.1f.".formatted(nome, media));
        if (media >= 7) {
            rotuloSituacao.setText("Aprovado");
            rotuloSituacao.setTextFill(Color.GREEN);
        } else {
            rotuloSituacao.setText(media >= 4 ? "Em recuperação" : "Reprovado");
            rotuloSituacao.setTextFill(Color.FIREBRICK);
        }
    }

    @FXML
    private void limpar() {
        for (TextField t : new TextField[] { campoAluno, campoNota1, campoNota2, campoNota3, campoNota4 }) {
            t.clear();
        }
        rotuloResultado.setText("");
        rotuloSituacao.setText("");
        campoAluno.requestFocus();
    }

    private void mostrarErro(String mensagem, TextField campo) {
        rotuloResultado.setText(mensagem);
        rotuloSituacao.setText("");
        campo.requestFocus();
        campo.selectAll();
    }
}
