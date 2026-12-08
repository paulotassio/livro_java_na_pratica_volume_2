/*
 * Java na prática — Volume 2
 * Capítulo 9 — Diálogos, várias janelas, tabelas e estilos
 * Gabarito — Questão 4
 * No livro: arquivo Agenda.java
 */
package questao4;

import java.util.Comparator;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Agenda {

    private final ObservableList<Contato> contatos = FXCollections.observableArrayList();

    public ObservableList<Contato> getContatos() {
        return contatos;
    }

    public void incluir(Contato c) {
        boolean repetido = contatos.stream().anyMatch(x -> x.nome().equalsIgnoreCase(c.nome()));
        if (repetido) {
            throw new IllegalArgumentException("Já existe um contato chamado " + c.nome() + ".");
        }
        contatos.add(c);
        contatos.sort(Comparator.comparing(Contato::nome, String.CASE_INSENSITIVE_ORDER));
    }

    public void substituir(Contato antigo, Contato novo) {
        contatos.set(contatos.indexOf(antigo), novo);
    }

    public void excluir(Contato c) {
        contatos.remove(c);
    }
}
