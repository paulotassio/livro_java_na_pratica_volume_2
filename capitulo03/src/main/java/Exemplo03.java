/*
 * Java na prática — Volume 2
 * Capítulo 3 — Lambdas e interfaces funcionais
 * Seção 3.3 — Interfaces funcionais
 * Valores digitados no exemplo do livro: 12 * 3 | 10 / 4 | 2 ^ 8 | 5 % 2
 */
@FunctionalInterface
interface Operacao {
    double calcular(double a, double b);
}

void main() {
    Map<String, Operacao> operacoes = Map.of(
            "+", (a, b) -> a + b,
            "-", (a, b) -> a - b,
            "*", (a, b) -> a * b,
            "/", (a, b) -> a / b,
            "^", Math::pow);

    for (int i = 0; i < 4; i++) {
        String[] partes = IO.readln("Conta: ").split(" ");
        double a = Double.parseDouble(partes[0]);
        double b = Double.parseDouble(partes[2]);
        Operacao op = operacoes.get(partes[1]);
        if (op == null) {
            IO.println("Operação desconhecida: " + partes[1]);
        } else {
            IO.println("= " + op.calcular(a, b));
        }
    }
}
