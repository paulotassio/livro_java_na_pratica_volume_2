/*
 * Java na prática — Volume 2
 * Capítulo 7 — Primeiros passos com JavaFX
 * Gabarito — Questão 1
 * No livro: arquivo App.java
 */
package questao1;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {

    private final TextField valor = new TextField();
    private final Label resultado = new Label();

    @Override
    public void start(Stage palco) {
        valor.setId("valor");
        valor.setPromptText("Temperatura");
        Button paraF = new Button("Para Fahrenheit");
        paraF.setOnAction(e -> converter(true));
        Button paraC = new Button("Para Celsius");
        paraC.setOnAction(e -> converter(false));

        VBox raiz = new VBox(10, valor, new HBox(10, paraF, paraC), resultado);
        raiz.setPadding(new Insets(20));
        palco.setScene(new Scene(raiz, 300, 150));
        palco.setTitle("Temperaturas");
        palco.show();
    }

    private void converter(boolean paraFahrenheit) {
        try {
            double t = Double.parseDouble(valor.getText().strip().replace(',', '.'));
            if (paraFahrenheit) {
                resultado.setText("%.1f °C = %.1f °F".formatted(t, t * 9 / 5 + 32));
            } else {
                resultado.setText("%.1f °F = %.1f °C".formatted(t, (t - 32) * 5 / 9));
            }
        } catch (NumberFormatException e) {
            resultado.setText("Digite um número, por exemplo 36,5.");
        }
    }

    static void main() {
        launch();
    }
}
