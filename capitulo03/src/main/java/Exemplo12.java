/*
 * Java na prática — Volume 2
 * Capítulo 3 — Lambdas e interfaces funcionais
 * Seção 3.8 — Resolvendo o new T() com um Supplier
 */
<T> List<T> criarVarios(int quantidade, Supplier<T> fabrica) {
    List<T> lista = new ArrayList<>();
    for (int i = 0; i < quantidade; i++) {
        lista.add(fabrica.get());
    }
    return lista;
}

void main() {
    List<StringBuilder> rascunhos = criarVarios(3, StringBuilder::new);
    rascunhos.get(0).append("primeiro");
    IO.println(rascunhos);

    List<List<String>> grupos = criarVarios(2, ArrayList::new);
    grupos.get(1).add("Ana");
    IO.println(grupos);
}
