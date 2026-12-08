/*
 * Java na prática — Volume 2
 * Capítulo 1 — Genéricos
 * Gabarito — Questão 5
 */
double maiorValor(List<? extends Number> numeros) {
    double maior = Double.NEGATIVE_INFINITY;
    for (Number n : numeros) {
        maior = Math.max(maior, n.doubleValue());
    }
    return maior;
}

void main() {
    IO.println(maiorValor(List.of(4, 9, 2)));
    IO.println(maiorValor(List.of(1.5, 0.5)));
}
