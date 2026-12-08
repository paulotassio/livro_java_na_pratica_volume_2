/*
 * Java na prática — Volume 2
 * Capítulo 7 — Primeiros passos com JavaFX
 * Gabarito — Questão 5
 * No livro: arquivo App.java
 */
package questao5;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {

    private final Slider peso = new Slider(30, 200, 70);
    private final Slider altura = new Slider(1.20, 2.20, 1.70);
    private final Label rotuloPeso = new Label();
    private final Label rotuloAltura = new Label();
    private final Label imc = new Label();

    @Override
    public void start(Stage palco) {
        peso.setId("peso");
        altura.setId("altura");
        imc.setStyle("-fx-font-size: 18px;");
        peso.valueProperty().addListener((p, antes, novo) -> atualizar());
        altura.valueProperty().addListener((p, antes, novo) -> atualizar());
        atualizar();

        VBox raiz = new VBox(10, rotuloPeso, peso, rotuloAltura, altura, imc);
        raiz.setPadding(new Insets(20));
        palco.setScene(new Scene(raiz, 320, 220));
        palco.setTitle("IMC");
        palco.show();
    }

    private void atualizar() {
        double p = peso.getValue();
        double a = altura.getValue();
        rotuloPeso.setText("Peso: %.0f kg".formatted(p));
        rotuloAltura.setText("Altura: %.2f m".formatted(a));
        imc.setText("IMC: %.1f".formatted(p / (a * a)));
    }

    static void main() {
        launch();
    }
}
