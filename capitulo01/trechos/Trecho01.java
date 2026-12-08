/*
 * Java na prática — Volume 2
 * Capítulo 1 — Genéricos
 * Exercícios práticos — enunciado da questão 5
 * Código do enunciado do exercício.
 */
double maiorValor(List<Number> numeros) {
    double maior = Double.NEGATIVE_INFINITY;
    for (Number n : numeros) {
        maior = Math.max(maior, n.doubleValue());
    }
    return maior;
}
