/*
 * Java na prática — Volume 2
 * Capítulo 5 — Anotações e reflexão
 * Seção 5.5 — Chamando métodos pela reflexão: um executor de testes
 * No livro: arquivo Calculadora.java
 */
package exemplo05;

public class Calculadora {

    public int somar(int a, int b) {
        return a + b;
    }

    public int dividir(int a, int b) {
        return a / b;
    }

    public double media(int... valores) {
        int soma = 0;
        for (int v : valores) {
            soma += v;
        }
        return soma / valores.length;
    }
}
