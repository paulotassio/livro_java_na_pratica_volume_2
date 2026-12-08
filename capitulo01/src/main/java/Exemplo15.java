/*
 * Java na prática — Volume 2
 * Capítulo 1 — Genéricos
 * Seção 1.6 — Curingas: ?, extends e super
 */
double somar(List<? extends Number> numeros) {
    double soma = 0;
    for (Number n : numeros) {
        soma += n.doubleValue();
    }
    return soma;
}

void main() {
    List<Integer> inteiros = List.of(1, 2, 3);
    List<Double> reais = List.of(1.5, 2.5);
    IO.println(somar(inteiros));
    IO.println(somar(reais));
}
