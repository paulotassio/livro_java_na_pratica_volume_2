/*
 * Java na prática — Volume 2
 * Capítulo 3 — Lambdas e interfaces funcionais
 * Seção 3.9 — Exemplo completo: regras de desconto
 */
record Compra(String cliente, double valor, int itens, boolean primeiraCompra) {
}

record Regra(String descricao, Predicate<Compra> condicao, Function<Compra, Double> desconto) {
}

void main() {
    List<Regra> regras = List.of(
            new Regra("primeira compra (10%)", Compra::primeiraCompra, c -> c.valor() * 0.10),
            new Regra("acima de R$ 200 (R$ 15)", c -> c.valor() > 200, c -> 15.0),
            new Regra("atacado, 10 itens ou mais (5%)", c -> c.itens() >= 10, c -> c.valor() * 0.05));

    List<Compra> compras = List.of(
            new Compra("Ana", 250.00, 3, true),
            new Compra("Bruno", 80.00, 12, false),
            new Compra("Carla", 50.00, 1, false));

    for (Compra c : compras) {
        IO.println(c.cliente() + " — R$ %.2f".formatted(c.valor()));
        double total = 0;
        for (Regra r : regras) {
            if (r.condicao().test(c)) {
                double d = r.desconto().apply(c);
                total += d;
                IO.println("   - %s: R$ %.2f".formatted(r.descricao(), d));
            }
        }
        IO.println("   A pagar: R$ %.2f".formatted(c.valor() - total));
    }
}
