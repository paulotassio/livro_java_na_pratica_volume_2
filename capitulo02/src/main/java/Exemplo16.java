/*
 * Java na prática — Volume 2
 * Capítulo 2 — O Collections Framework
 * Seção 2.6 — Comparator e a classe Collections
 */
record Produto(String nome, String categoria, double preco) {
}

void main() {
    List<Produto> produtos = new ArrayList<>(List.of(
            new Produto("Sabão", "limpeza", 12.90),
            new Produto("Café", "mercearia", 18.50),
            new Produto("Arroz", "mercearia", 7.90),
            new Produto("Detergente", "limpeza", 2.99),
            new Produto("Açúcar", "mercearia", 5.20)));

    produtos.sort(Comparator.comparing(Produto::categoria)
            .thenComparing(Produto::preco, Comparator.reverseOrder()));

    for (Produto p : produtos) {
        IO.println("%-10s %-11s %6.2f".formatted(p.categoria(), p.nome(), p.preco()));
    }
}
