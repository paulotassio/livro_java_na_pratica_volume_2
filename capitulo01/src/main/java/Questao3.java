/*
 * Java na prática — Volume 2
 * Capítulo 1 — Genéricos
 * Gabarito — Questão 3
 */
<T extends Comparable<T>> boolean estaOrdenada(List<T> lista) {
    for (int i = 1; i < lista.size(); i++) {
        if (lista.get(i - 1).compareTo(lista.get(i)) > 0) {
            return false;
        }
    }
    return true;
}

void main() {
    IO.println(estaOrdenada(List.of(1, 3, 5)));
    IO.println(estaOrdenada(List.of(2, 1)));
    IO.println(estaOrdenada(List.of("ana", "bia", "caio")));
}
