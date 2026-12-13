/*
 * Java na prática — Volume 2
 * Capítulo 10 — JavaFX e o Scene Builder
 * Gabarito — Questão 1
 * No livro: arquivo TemperaturasController.java
 */
package questao1;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class TemperaturasController {

    @FXML
    private TextField campoValor;
    @FXML
    private Label rotuloResultado;

    @FXML
    private void paraFahrenheit() {
        Double c = lerValor();
        if (c != null) {
            rotuloResultado.setText("%.1f °C = %.1f °F".formatted(c, c * 9 / 5 + 32));
        }
    }

    @FXML
    private void paraCelsius() {
        Double f = lerValor();
        if (f != null) {
            rotuloResultado.setText("%.1f °F = %.1f °C".formatted(f, (f - 32) * 5 / 9));
        }
    }

    private Double lerValor() {
        try {
            return Double.parseDouble(campoValor.getText().strip().replace(',', '.'));
        } catch (NumberFormatException e) {
            rotuloResultado.setText("Digite um número, como 36,5.");
            campoValor.requestFocus();
            return null;
        }
    }
}
