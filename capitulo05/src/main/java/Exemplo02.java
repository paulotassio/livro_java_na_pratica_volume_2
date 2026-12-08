/*
 * Java na prática — Volume 2
 * Capítulo 5 — Anotações e reflexão
 * Seção 5.1 — O que são anotações
 */
class Calculadora {
    /** @deprecated use {@link #media(double...)}, que aceita quantos valores quiser. */
    @Deprecated(since = "2.0", forRemoval = true)
    double mediaDeDois(double a, double b) {
        return (a + b) / 2;
    }

    double media(double... valores) {
        return Arrays.stream(valores).average().orElse(0);
    }
}

void main() {
    var calc = new Calculadora();
    IO.println(calc.mediaDeDois(6, 9));
    IO.println(calc.media(6, 9, 10));
}
