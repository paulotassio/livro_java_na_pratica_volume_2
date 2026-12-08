/*
 * Java na prática — Volume 2
 * Capítulo 8 — FXML, Scene Builder e o padrão MVC
 * Seção 8.5 — O padrão MVC
 * No livro: arquivo MediaController.java
 */
package exemplo04;

import java.util.ArrayList;
import java.util.List;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class MediaController {

    @FXML private TextField aluno;
    @FXML private TextField nota1;
    @FXML private TextField nota2;
    @FXML private TextField nota3;
    @FXML private TextField nota4;
    @FXML private Button calcular;
    @FXML private Label resultado;
    @FXML private Label situacao;

    private List<TextField> campos;

    @FXML
    private void initialize() {
        campos = List.of(nota1, nota2, nota3, nota4);
        calcular.disableProperty().bind(nota1.textProperty().isEmpty()
                .or(nota2.textProperty().isEmpty())
                .or(nota3.textProperty().isEmpty())
                .or(nota4.textProperty().isEmpty()));
    }

    @FXML
    private void calcular() {
        List<Double> notas = new ArrayList<>();
        for (TextField campo : campos) {
            try {
                notas.add(Double.parseDouble(campo.getText().strip().replace(',', '.')));
            } catch (NumberFormatException e) {
                mostrarErro("“" + campo.getText() + "” não é uma nota válida.", campo);
                return;
            }
        }
        try {
            Boletim boletim = new Boletim(notas);
            String nome = aluno.getText().isBlank() ? "O aluno" : aluno.getText().strip();
            resultado.setText("%s ficou com média %.1f.".formatted(nome, boletim.media()));
            situacao.setText(boletim.situacao().getDescricao());
            situacao.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: "
                    + (boletim.situacao() == Boletim.Situacao.APROVADO ? "green;" : "firebrick;"));
        } catch (IllegalArgumentException e) {
            mostrarErro(e.getMessage(), campos.getFirst());
        }
    }

    @FXML
    private void limpar() {
        aluno.clear();
        campos.forEach(TextField::clear);
        resultado.setText("");
        situacao.setText("");
        aluno.requestFocus();
    }

    private void mostrarErro(String mensagem, TextField campo) {
        resultado.setText(mensagem);
        situacao.setText("");
        campo.requestFocus();
        campo.selectAll();
    }
}
