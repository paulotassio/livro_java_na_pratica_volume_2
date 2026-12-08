/*
 * Java na prática — Volume 2
 * Capítulo 17 — Consumindo serviços da web com HttpClient
 * Seção 17.8 — Uma tela de consulta de CEP
 * No livro: arquivo App.java
 */
package exemplo02;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class App extends Application {

    private final TextField cep = new TextField();
    private final Button buscar = new Button("Buscar");
    private final TextField logradouro = new TextField();
    private final TextField bairro = new TextField();
    private final TextField cidade = new TextField();
    private final TextField uf = new TextField();
    private final Label situacao = new Label();
    private ConsultaCep consulta;

    @Override
    public void init() throws Exception {
        consulta = new ConsultaCep(System.getProperty("cep.servico", ConsultaCep.VIACEP));
    }

    @Override
    public void start(Stage palco) {
        cep.setId("cep");
        cep.setPromptText("00000-000");
        cep.setPrefColumnCount(9);
        buscar.setId("buscar");
        buscar.setDefaultButton(true);
        cidade.setId("cidade");
        for (TextField campo : new TextField[] {logradouro, bairro, cidade, uf}) {
            campo.setEditable(false);
        }
        uf.setPrefColumnCount(2);
        buscar.setOnAction(e -> buscar());

        GridPane grade = new GridPane(10, 10);
        grade.setPadding(new Insets(20));
        grade.addRow(0, new Label("CEP:"), new HBox(10, cep, buscar));
        grade.addRow(1, new Label("Logradouro:"), logradouro);
        grade.addRow(2, new Label("Bairro:"), bairro);
        grade.addRow(3, new Label("Cidade:"), new HBox(10, cidade, uf));
        grade.add(situacao, 0, 4, 2, 1);
        palco.setScene(new Scene(grade, 420, 230));
        palco.setTitle("Consulta de CEP");
        palco.show();
    }

    private void buscar() {
        String digitado = cep.getText();
        try {
            ConsultaCep.limpar(digitado);
        } catch (IllegalArgumentException e) {
            situacao.setText(e.getMessage());
            return;
        }
        buscar.setDisable(true);
        situacao.setText("Consultando...");
        consulta.buscarAssincrono(digitado).whenComplete((resultado, erro) -> Platform.runLater(() -> {
            buscar.setDisable(false);
            if (erro != null) {
                situacao.setText("Não foi possível consultar o CEP. Verifique a conexão.");
            } else if (resultado.isEmpty()) {
                situacao.setText("CEP não encontrado.");
            } else {
                Endereco e = resultado.get();
                logradouro.setText(e.logradouro());
                bairro.setText(e.bairro());
                cidade.setText(e.cidade());
                uf.setText(e.uf());
                situacao.setText("Endereço encontrado.");
            }
        }));
    }

    static void main() {
        launch();
    }
}
