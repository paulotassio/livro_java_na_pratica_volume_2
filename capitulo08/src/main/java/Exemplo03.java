/*
 * Java na prática — Volume 2
 * Capítulo 8 — FXML, Scene Builder e o padrão MVC
 * Seção 8.4 — Ligações (bindings)
 */
import javafx.beans.binding.*;
import javafx.beans.property.*;

void main() {
    DoubleProperty largura = new SimpleDoubleProperty(3);
    DoubleProperty altura = new SimpleDoubleProperty(4);
    NumberBinding area = largura.multiply(altura);
    StringExpression descricao = Bindings.format("Retângulo %.1f x %.1f, área %.1f", largura, altura, area);

    IO.println(descricao.get());
    largura.set(10);
    IO.println(descricao.get());

    StringProperty copia = new SimpleStringProperty();
    copia.bind(descricao);
    altura.set(2.5);
    IO.println(copia.get());
}
