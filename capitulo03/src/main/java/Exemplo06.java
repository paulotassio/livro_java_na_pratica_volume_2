/*
 * Java na prática — Volume 2
 * Capítulo 3 — Lambdas e interfaces funcionais
 * Seção 3.4 — As interfaces funcionais do Java
 */
void main() {
    Predicate<Integer> par = n -> n % 2 == 0;
    Predicate<Integer> positivo = n -> n > 0;
    Predicate<Integer> parEPositivo = par.and(positivo);
    Predicate<Integer> impar = par.negate();

    for (int n : List.of(4, -6, 7)) {
        IO.println(n + ": par e positivo? " + parEPositivo.test(n) + "; ímpar? " + impar.test(n));
    }

    Function<String, String> limpar = String::strip;
    Function<String, String> padronizar = limpar.andThen(String::toLowerCase)
            .andThen(s -> s.replace(" ", "-"));
    IO.println(padronizar.apply("   Java na Prática   "));
}
