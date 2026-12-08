/*
 * Java na prática — Volume 2
 * Capítulo 8 — FXML, Scene Builder e o padrão MVC
 * Seção 8.3 — Propriedades
 */
import javafx.beans.property.*;

class Produto {
    private final StringProperty nome = new SimpleStringProperty();
    private final DoubleProperty preco = new SimpleDoubleProperty();

    Produto(String nome, double preco) {
        setNome(nome);
        setPreco(preco);
    }

    String getNome() { return nome.get(); }
    void setNome(String valor) { nome.set(valor); }
    StringProperty nomeProperty() { return nome; }

    double getPreco() { return preco.get(); }
    void setPreco(double valor) { preco.set(valor); }
    DoubleProperty precoProperty() { return preco; }
}

void main() {
    Produto cafe = new Produto("Café", 18.50);
    cafe.precoProperty().addListener((p, antigo, novo) ->
            IO.println("Preço de " + cafe.getNome() + " mudou de " + antigo + " para " + novo));
    cafe.setPreco(19.90);
    cafe.setPreco(19.90);
    cafe.setPreco(17.00);
}
