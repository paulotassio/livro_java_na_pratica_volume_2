/*
 * Java na prática — Volume 2
 * Capítulo 9 — Diálogos, várias janelas, tabelas e estilos
 * Seção 9.6 — Exemplo completo: controle de estoque
 * No livro: arquivo ProdutoFormController.java
 */
package exemplo03;

import java.util.Optional;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Spinner;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class ProdutoFormController {

    @FXML private TextField codigo;
    @FXML private TextField nome;
    @FXML private Spinner<Integer> quantidade;
    @FXML private TextField preco;

    private Produto resultado;

    public void editar(Produto p) {
        codigo.setText(p.codigo());
        codigo.setDisable(true);
        nome.setText(p.nome());
        quantidade.getValueFactory().setValue(p.quantidade());
        preco.setText("%.2f".formatted(p.preco()));
    }

    public Optional<Produto> getResultado() {
        return Optional.ofNullable(resultado);
    }

    @FXML
    private void salvar() {
        try {
            double valor = Double.parseDouble(preco.getText().strip().replace(".", "").replace(',', '.'));
            resultado = new Produto(codigo.getText().strip().toUpperCase(), nome.getText(),
                    quantidade.getValue(), valor);
            fechar();
        } catch (NumberFormatException e) {
            erro("O preço deve ser um número, como 12,50.");
        } catch (IllegalArgumentException e) {
            erro(e.getMessage());
        }
    }

    @FXML
    private void cancelar() {
        resultado = null;
        fechar();
    }

    private void erro(String mensagem) {
        Alert alerta = new Alert(Alert.AlertType.ERROR, mensagem);
        alerta.initOwner(codigo.getScene().getWindow());
        alerta.setHeaderText("Dados inválidos");
        alerta.showAndWait();
    }

    private void fechar() {
        ((Stage) codigo.getScene().getWindow()).close();
    }
}
