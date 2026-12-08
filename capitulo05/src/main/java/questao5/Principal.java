/*
 * Java na prática — Volume 2
 * Capítulo 5 — Anotações e reflexão
 * Gabarito — Questão 5
 * Valores digitados no exemplo do livro: ajuda | voar | sair
 * No livro: arquivo Principal.java
 */
package questao5;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

public class Principal {

    void main() throws ReflectiveOperationException {
        Comandos comandos = new Comandos();
        Map<String, Method> mapa = new HashMap<>();
        for (Method m : Comandos.class.getDeclaredMethods()) {
            Comando c = m.getAnnotation(Comando.class);
            if (c != null) {
                mapa.put(c.nome(), m);
            }
        }

        String nome;
        do {
            nome = IO.readln("> ").strip();
            Method m = mapa.get(nome);
            if (m == null) {
                IO.println("  Comando desconhecido. Digite ajuda.");
            } else {
                m.invoke(comandos);
            }
        } while (!nome.equals("sair"));
    }
}
