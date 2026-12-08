/*
 * Java na prática — Volume 2
 * Capítulo 3 — Lambdas e interfaces funcionais
 * Seção 3.4 — As interfaces funcionais do Java
 */
<T> List<T> filtrar(List<T> lista, Predicate<T> criterio) {
    List<T> resultado = new ArrayList<>();
    for (T item : lista) {
        if (criterio.test(item)) {
            resultado.add(item);
        }
    }
    return resultado;
}

<T, R> List<R> transformar(List<T> lista, Function<T, R> funcao) {
    List<R> resultado = new ArrayList<>();
    for (T item : lista) {
        resultado.add(funcao.apply(item));
    }
    return resultado;
}

void main() {
    List<Integer> numeros = List.of(5, -2, 8, 0, -7, 3);
    IO.println(filtrar(numeros, n -> n > 0));
    IO.println(transformar(numeros, n -> n * n));

    List<String> nomes = List.of("ana", "bruno", "carla");
    IO.println(transformar(nomes, s -> s.length()));
    IO.println(filtrar(nomes, s -> s.contains("r")));
}
