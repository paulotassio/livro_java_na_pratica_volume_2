/*
 * Java na prática — Volume 2
 * Capítulo 5 — Anotações e reflexão
 * Seção 5.5 — Chamando métodos pela reflexão: um executor de testes
 * No livro: arquivo Principal.java
 */
package exemplo05;

public class Principal {

    void main() throws ReflectiveOperationException {
        Executor.executar(TestesDaCalculadora.class);
    }
}
