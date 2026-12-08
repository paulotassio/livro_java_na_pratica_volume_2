/*
 * Java na prática — Volume 2
 * Capítulo 8 — FXML, Scene Builder e o padrão MVC
 * Gabarito — Questão 2
 * No livro: arquivo App.java
 */
package questao2;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage palco) {
        Slider vermelho = new Slider(0, 255, 128);
        vermelho.setId("vermelho");
        Slider verde = new Slider(0, 255, 128);
        verde.setId("verde");
        Label valorVermelho = new Label();
        Label valorVerde = new Label();
        valorVermelho.textProperty().bind(vermelho.valueProperty().asString("%.0f"));
        valorVerde.textProperty().bind(verde.valueProperty().asString("%.0f"));

        Rectangle amostra = new Rectangle(240, 80);
        Runnable pintar = () -> amostra.setFill(
                Color.rgb((int) vermelho.getValue(), (int) verde.getValue(), 128));
        vermelho.valueProperty().addListener((p, a, n) -> pintar.run());
        verde.valueProperty().addListener((p, a, n) -> pintar.run());
        pintar.run();

        GridPane grade = new GridPane(10, 10);
        grade.setPadding(new Insets(20));
        grade.addRow(0, new Label("Vermelho:"), vermelho, valorVermelho);
        grade.addRow(1, new Label("Verde:"), verde, valorVerde);
        grade.add(amostra, 0, 2, 3, 1);
        palco.setScene(new Scene(grade, 330, 200));
        palco.setTitle("Cores");
        palco.show();
    }

    static void main() {
        launch();
    }
}
