/*
 * Java na prática — Volume 2
 * Capítulo 7 — Primeiros passos com JavaFX
 * Seção 7.8 — Exemplo completo: média do aluno
 * No livro: arquivo App.java
 */
package exemplo07;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {

    private final TextField aluno = new TextField();
    private final TextField[] notas = new TextField[4];
    private final Label resultado = new Label();
    private final Label situacao = new Label();

    @Override
    public void start(Stage palco) {
        aluno.setId("aluno");
        HBox caixasDeNotas = new HBox(8);
        for (int i = 0; i < notas.length; i++) {
            notas[i] = new TextField();
            notas[i].setId("nota" + (i + 1));
            notas[i].setPrefColumnCount(4);
            notas[i].setPromptText((i + 1) + "º bim.");
            notas[i].setOnAction(e -> calcular());
            caixasDeNotas.getChildren().add(notas[i]);
        }

        Button calcular = new Button("Calcular");
        calcular.setId("calcular");
        calcular.setDefaultButton(true);
        calcular.setOnAction(e -> calcular());
        Button limpar = new Button("Limpar");
        limpar.setOnAction(e -> limpar());

        GridPane grade = new GridPane(10, 10);
        grade.addRow(0, new Label("Aluno:"), aluno);
        grade.addRow(1, new Label("Notas:"), caixasDeNotas);

        HBox botoes = new HBox(10, limpar, calcular);
        botoes.setAlignment(Pos.CENTER_RIGHT);
        situacao.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        VBox raiz = new VBox(15, grade, botoes, resultado, situacao);
        raiz.setPadding(new Insets(20));
        palco.setScene(new Scene(raiz, 420, 260));
        palco.setTitle("Média do aluno");
        palco.show();
    }

    private void calcular() {
        double soma = 0;
        for (int i = 0; i < notas.length; i++) {
            double nota;
            try {
                nota = Double.parseDouble(notas[i].getText().strip().replace(',', '.'));
            } catch (NumberFormatException e) {
                mostrarErro("A nota do " + (i + 1) + "º bimestre não é um número.", i);
                return;
            }
            if (nota < 0 || nota > 10) {
                mostrarErro("A nota do " + (i + 1) + "º bimestre deve estar entre 0 e 10.", i);
                return;
            }
            soma += nota;
        }
        double media = soma / notas.length;
        String nome = aluno.getText().isBlank() ? "O aluno" : aluno.getText().strip();
        resultado.setText("%s ficou com média %.1f.".formatted(nome, media));
        if (media >= 7) {
            situacao.setText("Aprovado");
            situacao.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: green;");
        } else {
            situacao.setText(media >= 4 ? "Em recuperação" : "Reprovado");
            situacao.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: firebrick;");
        }
    }

    private void mostrarErro(String mensagem, int indice) {
        resultado.setText(mensagem);
        situacao.setText("");
        notas[indice].requestFocus();
        notas[indice].selectAll();
    }

    private void limpar() {
        aluno.clear();
        for (TextField t : notas) {
            t.clear();
        }
        resultado.setText("");
        situacao.setText("");
        aluno.requestFocus();
    }

    static void main() {
        launch();
    }
}
