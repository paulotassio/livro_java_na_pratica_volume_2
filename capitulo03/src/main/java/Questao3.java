/*
 * Java na prática — Volume 2
 * Capítulo 3 — Lambdas e interfaces funcionais
 * Gabarito — Questão 3
 * Valores digitados no exemplo do livro: Java na Prática | inverter
 */
void main() {
    Map<String, UnaryOperator<String>> transformacoes = Map.of(
            "maiusculas", String::toUpperCase,
            "minusculas", String::toLowerCase,
            "inverter", s -> new StringBuilder(s).reverse().toString(),
            "sem espacos", s -> s.replace(" ", ""));

    String texto = IO.readln("Texto: ");
    String nome = IO.readln("Transformação: ");
    UnaryOperator<String> t = transformacoes.get(nome);
    if (t == null) {
        IO.println("Transformações disponíveis: " + new TreeSet<>(transformacoes.keySet()));
    } else {
        IO.println(t.apply(texto));
    }
}
