/*
 * Java na prática — Volume 2
 * Capítulo 6 — Testes automatizados com JUnit
 * Gabarito — Questão 3
 * No livro: arquivo Frete.java
 */
package questao3;

public class Frete {
    public static double calcular(double pesoKg, double valorCompra) {
        if (valorCompra > 300) {
            return 0;
        }
        if (pesoKg <= 1) {
            return 10;
        }
        if (pesoKg <= 5) {
            return 18;
        }
        return 18 + (pesoKg - 5) * 3;
    }
}
