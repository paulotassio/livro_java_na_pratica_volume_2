/*
 * Java na prática — Volume 2
 * Capítulo 8 — FXML, Scene Builder e o padrão MVC
 * Gabarito — Questão 4
 * No livro: arquivo AgendaController.java
 */
package questao4;

import javafx.beans.binding.Bindings;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

public class AgendaController {

    @FXML private TextField pesquisa;
    @FXML private CheckBox somenteComEmail;
    @FXML private ListView<Contato> lista;
    @FXML private Label total;
    @FXML private TextField nome;
    @FXML private TextField telefone;
    @FXML private TextField email;
    @FXML private Button salvar;
    @FXML private Button excluir;
    @FXML private Label mensagem;

    private final Agenda agenda = new Agenda();
    private FilteredList<Contato> filtrados;

    @FXML
    private void initialize() {
        agenda.incluir(new Contato("Bruno Lima", "(81) 99999-1111", "bruno@email.com"));
        agenda.incluir(new Contato("Ana Souza", "(81) 98888-2222", ""));
        agenda.incluir(new Contato("Carla Dias", "(83) 97777-3333", "carla@escola.edu.br"));

        filtrados = new FilteredList<>(agenda.getContatos());
        lista.setItems(filtrados);
        pesquisa.textProperty().addListener((p, antes, texto) -> filtrar());
        somenteComEmail.selectedProperty().addListener((p, antes, marcada) -> filtrar());

        total.textProperty().bind(Bindings.size(filtrados).asString("%d contato(s)"));
        excluir.disableProperty().bind(lista.getSelectionModel().selectedItemProperty().isNull());
        salvar.disableProperty().bind(nome.textProperty().isEmpty().or(telefone.textProperty().isEmpty()));

        lista.getSelectionModel().selectedItemProperty().addListener((p, antes, c) -> mostrar(c));
    }

    private void filtrar() {
        String texto = pesquisa.getText().strip().toLowerCase();
        boolean exigirEmail = somenteComEmail.isSelected();
        filtrados.setPredicate(c -> c.nome().toLowerCase().contains(texto)
                && (!exigirEmail || !c.email().isBlank()));
    }

    private void mostrar(Contato c) {
        nome.setText(c == null ? "" : c.nome());
        telefone.setText(c == null ? "" : c.telefone());
        email.setText(c == null ? "" : c.email());
        mensagem.setText("");
    }

    @FXML
    private void novo() {
        lista.getSelectionModel().clearSelection();
        mostrar(null);
        nome.requestFocus();
    }

    @FXML
    private void salvar() {
        try {
            Contato contato = new Contato(nome.getText(), telefone.getText().strip(), email.getText().strip());
            Contato selecionado = lista.getSelectionModel().getSelectedItem();
            if (selecionado == null) {
                agenda.incluir(contato);
                mensagem.setText("Contato incluído.");
            } else {
                agenda.substituir(selecionado, contato);
                mensagem.setText("Alterações salvas.");
            }
            lista.getSelectionModel().select(contato);
        } catch (IllegalArgumentException e) {
            mensagem.setText(e.getMessage());
        }
    }

    @FXML
    private void excluir() {
        Contato c = lista.getSelectionModel().getSelectedItem();
        agenda.excluir(c);
        mensagem.setText(c.nome() + " foi excluído(a).");
    }
}
