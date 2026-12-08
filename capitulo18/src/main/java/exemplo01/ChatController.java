/*
 * Java na prática — Volume 2
 * Capítulo 18 — Projeto final: um chat com interface gráfica
 * Seção 18.6 — A interface gráfica
 * No livro: arquivo ChatController.java
 */
package exemplo01;

import java.io.IOException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;

public class ChatController {

    private static final DateTimeFormatter HORA = DateTimeFormatter.ofPattern("HH:mm");

    @FXML private TextField servidor;
    @FXML private TextField porta;
    @FXML private TextField nome;
    @FXML private Button conectar;
    @FXML private ListView<String> mensagens;
    @FXML private ListView<String> usuarios;
    @FXML private HBox areaDeEnvio;
    @FXML private TextField texto;
    @FXML private Label situacao;

    private ClienteChat cliente;

    @FXML
    private void conectar() {
        if (!Protocolo.nomeValido(nome.getText().strip())) {
            situacao.setText("Escolha um nome de 2 a 15 letras ou números, sem espaços.");
            return;
        }
        try {
            cliente = new ClienteChat();
            cliente.conectar(servidor.getText().strip(), Integer.parseInt(porta.getText().strip()),
                    nome.getText().strip(), this::receber);
            situacao.setText("Conectando...");
        } catch (NumberFormatException e) {
            situacao.setText("A porta deve ser um número.");
        } catch (IOException e) {
            situacao.setText("Não foi possível conectar: " + e.getMessage());
        }
    }

    private void receber(Mensagem m) {
        Platform.runLater(() -> {
            String agora = LocalTime.now().format(HORA);
            switch (m.tipo()) {
                case BEMVINDO -> {
                    situacao.setText("Conectado como " + m.nome() + ".");
                    conectar.setDisable(true);
                    areaDeEnvio.setDisable(false);
                    texto.requestFocus();
                }
                case ERRO -> {
                    situacao.setText(m.texto());
                    desconectar();
                }
                case MSG -> mensagens.getItems().add("[" + agora + "] " + m.nome() + ": " + m.texto());
                case ENTROU -> mensagens.getItems().add("— " + m.nome() + " entrou na conversa —");
                case SAIU -> {
                    if (m.nome().isEmpty()) {
                        situacao.setText("Desconectado.");
                        conectar.setDisable(false);
                        areaDeEnvio.setDisable(true);
                        usuarios.getItems().clear();
                    } else {
                        mensagens.getItems().add("— " + m.nome() + " saiu da conversa —");
                    }
                }
                case USUARIOS -> usuarios.getItems().setAll(m.usuarios());
                default -> { }
            }
            mensagens.scrollTo(mensagens.getItems().size() - 1);
        });
    }

    @FXML
    private void enviar() {
        cliente.enviar(texto.getText());
        texto.clear();
    }

    public void desconectar() {
        if (cliente != null) {
            try {
                cliente.close();
            } catch (IOException e) {
                // nada a fazer: a conexão já estava fechada
            }
            cliente = null;
        }
    }
}
