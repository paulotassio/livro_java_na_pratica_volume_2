/*
 * Java na prática — Volume 2
 * Capítulo 1 — Genéricos
 * Gabarito — Questão 2
 */
<T> List<T> repetir(T valor, int vezes) {
    List<T> lista = new ArrayList<>();
    for (int i = 0; i < vezes; i++) {
        lista.add(valor);
    }
    return lista;
}

void main() {
    IO.println(repetir("eco", 3));
    IO.println(repetir(7, 4));
}
