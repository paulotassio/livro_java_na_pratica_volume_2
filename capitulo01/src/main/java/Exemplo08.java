/*
 * Java na prática — Volume 2
 * Capítulo 1 — Genéricos
 * Seção 1.4 — Métodos genéricos
 */
<T> void mostrarTodos(List<T> lista) {
    int posicao = 1;
    for (T item : lista) {
        IO.println(posicao + ". " + item);
        posicao++;
    }
}

<T> T ultimo(List<T> lista) {
    return lista.get(lista.size() - 1);
}

void main() {
    List<String> frutas = List.of("maçã", "banana", "uva");
    mostrarTodos(frutas);

    String fruta = ultimo(frutas);
    Integer numero = ultimo(List.of(10, 20, 30));
    IO.println("Última fruta: " + fruta + "; último número: " + numero);
}
