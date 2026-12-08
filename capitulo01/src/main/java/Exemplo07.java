/*
 * Java na prática — Volume 2
 * Capítulo 1 — Genéricos
 * Seção 1.3 — Vários parâmetros de tipo e records genéricos
 */
record Par<A, B>(A primeiro, B segundo) {
}

Par<Integer, Integer> menorEMaior(List<Integer> numeros) {
    int menor = numeros.getFirst();
    int maior = numeros.getFirst();
    for (int n : numeros) {
        menor = Math.min(menor, n);
        maior = Math.max(maior, n);
    }
    return new Par<>(menor, maior);
}

void main() {
    var extremos = menorEMaior(List.of(7, 3, 12, 5, 9));
    IO.println("Menor: " + extremos.primeiro());
    IO.println("Maior: " + extremos.segundo());
}
