/*
 * Java na prática — Volume 2
 * Capítulo 7 — Primeiros passos com JavaFX
 * Seção 7.4 — Controles e eventos
 * Trecho citado no texto do livro: não é um programa completo.
 */
public class App extends Application {

    private final TextField campoNome = new TextField();
    private final Label resposta = new Label();

    @Override
    public void start(Stage palco) {
        Button botao = new Button("Cumprimentar");
        botao.setOnAction(e -> cumprimentar());
        campoNome.setOnAction(e -> cumprimentar());
        // ... monta a cena como antes
    }

    private void cumprimentar() {
        String nome = campoNome.getText().strip();
        resposta.setText(nome.isEmpty() ? "Você não digitou o seu nome." : "Olá, " + nome + "!");
    }
}
