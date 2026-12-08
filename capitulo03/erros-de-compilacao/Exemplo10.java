/*
 * Java na prática — Volume 2
 * Capítulo 3 — Lambdas e interfaces funcionais
 * Seção 3.6 — Lambdas e variáveis externas
 */
void main() {
    int total = 0;
    List.of(1, 2, 3).forEach(n -> total += n);
    IO.println(total);
}
