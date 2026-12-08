/*
 * Java na prática — Volume 2
 * Capítulo 3 — Lambdas e interfaces funcionais
 * Seção 3.7 — Referências a métodos
 */
record Cliente(String nome) {
}

void main() {
    List<String> textos = List.of("10", "25", "7");

    Function<String, Integer> converter = Integer::parseInt;
    IO.println(converter.apply("42") + 1);

    String saudacao = "Olá, ";
    Function<String, String> saudar = saudacao::concat;
    IO.println(saudar.apply("Ana"));

    Function<String, String> maiusculas = String::toUpperCase;
    IO.println(maiusculas.apply("java"));

    Function<String, Cliente> novoCliente = Cliente::new;
    IO.println(novoCliente.apply("Bruno"));

    List<Integer> numeros = new ArrayList<>();
    textos.forEach(t -> numeros.add(Integer.parseInt(t)));
    numeros.forEach(IO::println);
}
