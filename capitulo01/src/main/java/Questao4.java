/*
 * Java na prática — Volume 2
 * Capítulo 1 — Genéricos
 * Gabarito — Questão 4
 */
record Intervalo<T extends Comparable<T>>(T inicio, T fim) {
    Intervalo {
        if (inicio.compareTo(fim) > 0) {
            throw new IllegalArgumentException("O início não pode ser maior que o fim.");
        }
    }

    boolean contem(T valor) {
        return valor.compareTo(inicio) >= 0 && valor.compareTo(fim) <= 0;
    }
}

void main() {
    var faixa = new Intervalo<>(18, 65);
    IO.println("30 está na faixa? " + faixa.contem(30));
    IO.println("70 está na faixa? " + faixa.contem(70));

    var ferias = new Intervalo<>(LocalDate.of(2026, 7, 1), LocalDate.of(2026, 7, 31));
    IO.println("15/07 é férias? " + ferias.contem(LocalDate.of(2026, 7, 15)));

    try {
        new Intervalo<>(10, 1);
    } catch (IllegalArgumentException e) {
        IO.println("Erro: " + e.getMessage());
    }
}
