/*
 * Java na prática — Volume 2
 * Capítulo 5 — Anotações e reflexão
 * Gabarito — Questão 5
 * No livro: arquivo Comandos.java
 */
package questao5;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Comparator;

public class Comandos {

    @Comando(nome = "ajuda", descricao = "lista os comandos disponíveis")
    public void ajuda() {
        Arrays.stream(Comandos.class.getDeclaredMethods())
                .map(m -> m.getAnnotation(Comando.class))
                .filter(c -> c != null)
                .sorted(Comparator.comparing(Comando::nome))
                .forEach(c -> IO.println("  " + c.nome() + " — " + c.descricao()));
    }

    @Comando(nome = "data", descricao = "mostra a data de hoje")
    public void data() {
        IO.println("  Hoje é " + LocalDate.now() + ".");
    }

    @Comando(nome = "sair", descricao = "encerra o programa")
    public void sair() {
        IO.println("  Até logo!");
    }
}
