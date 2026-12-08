/*
 * Java na prática — Volume 2
 * Capítulo 7 — Primeiros passos com JavaFX
 * Seção 7.5 — Painéis de layout
 * No livro: arquivo App.java
 */
package exemplo03;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage palco) {
        GridPane grade = new GridPane();
        grade.setHgap(10);
        grade.setVgap(10);
        grade.setPadding(new Insets(20));

        TextField nome = new TextField();
        nome.setId("nome");
        TextField email = new TextField();
        email.setId("email");
        TextArea mensagem = new TextArea();
        mensagem.setPrefRowCount(4);

        grade.add(new Label("Nome:"), 0, 0);
        grade.add(nome, 1, 0);
        grade.add(new Label("E-mail:"), 0, 1);
        grade.add(email, 1, 1);
        Label rotuloMensagem = new Label("Mensagem:");
        grade.add(rotuloMensagem, 0, 2);
        grade.add(mensagem, 1, 2);
        GridPane.setValignment(rotuloMensagem, VPos.TOP);

        HBox botoes = new HBox(10, new Button("Limpar"), new Button("Enviar"));
        botoes.setAlignment(Pos.CENTER_RIGHT);
        grade.add(botoes, 1, 3);

        ColumnConstraints colunaRotulos = new ColumnConstraints();
        colunaRotulos.setMinWidth(Region.USE_PREF_SIZE);
        ColumnConstraints colunaCampos = new ColumnConstraints();
        colunaCampos.setHgrow(Priority.ALWAYS);
        grade.getColumnConstraints().addAll(colunaRotulos, colunaCampos);

        palco.setScene(new Scene(grade, 420, 260));
        palco.setTitle("Fale conosco");
        palco.show();
    }

    static void main() {
        launch();
    }
}
