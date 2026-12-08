/*
 * Java na prática — Volume 2
 * Capítulo 8 — FXML, Scene Builder e o padrão MVC
 * Gabarito — Questão 1
 * No livro: arquivo TemperaturasController.java
 */
package questao1;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class TemperaturasController {

    @FXML private TextField valor;
    @FXML private Label resultado;

    @FXML
    private void paraFahrenheit() {
        Double t = lerValor();
        if (t != null) {
            resultado.setText("%.1f °C = %.1f °F".formatted(t, Conversor.paraFahrenheit(t)));
        }
    }

    @FXML
    private void paraCelsius() {
        Double t = lerValor();
        if (t != null) {
            resultado.setText("%.1f °F = %.1f °C".formatted(t, Conversor.paraCelsius(t)));
        }
    }

    private Double lerValor() {
        try {
            return Double.parseDouble(valor.getText().strip().replace(',', '.'));
        } catch (NumberFormatException e) {
            resultado.setText("Digite um número, por exemplo 36,5.");
            return null;
        }
    }
}
