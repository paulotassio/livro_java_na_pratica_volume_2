/*
 * Java na prática — Volume 2
 * Capítulo 3 — Lambdas e interfaces funcionais
 * Seção 3.5 — Lambdas nas coleções
 */
void main() {
    Map<String, Integer> estoque = new TreeMap<>(Map.of("caneta", 40, "lápis", 12, "borracha", 3));
    estoque.replaceAll((produto, qtd) -> qtd + 10);
    estoque.forEach((produto, qtd) -> IO.println(produto + ": " + qtd));
    estoque.entrySet().removeIf(e -> e.getValue() > 20);
    IO.println("Estoque baixo: " + estoque.keySet());
}
