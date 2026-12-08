/*
 * Java na prática — Volume 2
 * Capítulo 3 — Lambdas e interfaces funcionais
 * Seção 3.4 — As interfaces funcionais do Java
 */
void main() {
    Predicate<String> vazio = s -> s.isBlank();
    Function<String, Integer> tamanho = s -> s.length();
    Consumer<String> gritar = s -> IO.println(s.toUpperCase() + "!");
    Supplier<LocalDate> hoje = () -> LocalDate.of(2026, 3, 15);

    IO.println(vazio.test("   "));
    IO.println(tamanho.apply("Recife"));
    gritar.accept("vamos programar");
    IO.println(hoje.get().getDayOfWeek());
}
