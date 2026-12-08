/*
 * Java na prática — Volume 2
 * Capítulo 6 — Testes automatizados com JUnit
 * Exercícios práticos — enunciado da questão 3
 * Código do enunciado do exercício.
 */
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
