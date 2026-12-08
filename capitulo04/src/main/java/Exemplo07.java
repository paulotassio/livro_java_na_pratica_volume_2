/*
 * Java na prática — Volume 2
 * Capítulo 4 — Streams e Optional
 * Seção 4.5 — Streams numéricos
 */
record Produto(String nome, double preco, int estoque) {
}

void main() {
    List<Produto> produtos = List.of(
            new Produto("Arroz", 7.90, 40), new Produto("Café", 18.50, 12),
            new Produto("Açúcar", 5.20, 25), new Produto("Óleo", 9.80, 0));

    int unidades = produtos.stream().mapToInt(Produto::estoque).sum();
    double valorEstoque = produtos.stream().mapToDouble(p -> p.preco() * p.estoque()).sum();
    double precoMedio = produtos.stream().mapToDouble(Produto::preco).average().orElse(0);

    IO.println("Unidades em estoque: " + unidades);
    IO.println("Valor do estoque: R$ %.2f".formatted(valorEstoque));
    IO.println("Preço médio: R$ %.2f".formatted(precoMedio));

    DoubleSummaryStatistics est = produtos.stream().mapToDouble(Produto::preco).summaryStatistics();
    IO.println("Preços de R$ %.2f a R$ %.2f em %d produtos".formatted(est.getMin(), est.getMax(), est.getCount()));
}
