/*
 * Java na prática — Volume 2
 * Capítulo 3 — Lambdas e interfaces funcionais
 * Seção 3.3 — Interfaces funcionais
 */
@FunctionalInterface
interface Operacao {
    double calcular(double a, double b);
}

void mostrar(String nome, Operacao op, double a, double b) {
    IO.println(nome + "(" + a + ", " + b + ") = " + op.calcular(a, b));
}

void main() {
    Operacao soma = (a, b) -> a + b;
    Operacao potencia = (a, b) -> Math.pow(a, b);

    mostrar("soma", soma, 7, 3);
    mostrar("potência", potencia, 2, 10);
    mostrar("média", (a, b) -> (a + b) / 2, 7, 8);
}
