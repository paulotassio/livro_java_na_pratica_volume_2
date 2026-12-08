/*
 * Java na prática — Volume 2
 * Capítulo 3 — Lambdas e interfaces funcionais
 * Seção 3.6 — Lambdas e variáveis externas
 */
void main() {
    double limite = 10.0;
    List<Double> precos = List.of(4.5, 12.0, 9.9, 30.0);
    IO.println(precos.stream().filter(p -> p <= limite).toList());
}
