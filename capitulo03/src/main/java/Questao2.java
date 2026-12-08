/*
 * Java na prática — Volume 2
 * Capítulo 3 — Lambdas e interfaces funcionais
 * Gabarito — Questão 2
 */
<T> int contar(List<T> lista, Predicate<T> criterio) {
    int total = 0;
    for (T item : lista) {
        if (criterio.test(item)) {
            total++;
        }
    }
    return total;
}

void main() {
    List<Integer> numeros = List.of(3, 8, 12, 5, 20, 7);
    Predicate<Integer> par = n -> n % 2 == 0;
    Predicate<Integer> maiorQue6 = n -> n > 6;
    IO.println("Pares: " + contar(numeros, par));
    IO.println("Maiores que 6: " + contar(numeros, maiorQue6));
    IO.println("Pares e maiores que 6: " + contar(numeros, par.and(maiorQue6)));
}
