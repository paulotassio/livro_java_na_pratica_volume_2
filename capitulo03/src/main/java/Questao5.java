/*
 * Java na prática — Volume 2
 * Capítulo 3 — Lambdas e interfaces funcionais
 * Gabarito — Questão 5
 */
Function<Double, Double> aplicarPercentual(double percentual) {
    return valor -> valor * (1 + percentual / 100);
}

void main() {
    Function<Double, Double> reajuste = aplicarPercentual(8);
    Function<Double, Double> promocao = aplicarPercentual(-15);
    double preco = 100.00;
    IO.println("Reajuste: R$ %.2f".formatted(reajuste.apply(preco)));
    IO.println("Promoção: R$ %.2f".formatted(promocao.apply(preco)));
    IO.println("Reajuste e depois promoção: R$ %.2f".formatted(reajuste.andThen(promocao).apply(preco)));
}
