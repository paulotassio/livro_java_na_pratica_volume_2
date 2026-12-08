/*
 * Java na prática — Volume 2
 * Capítulo 2 — O Collections Framework
 * Gabarito — Questão 4
 */
Map<String, Set<String>> agenda = new TreeMap<>();

void adicionar(String nome, String telefone) {
    boolean novo = agenda.computeIfAbsent(nome, n -> new LinkedHashSet<>()).add(telefone);
    if (!novo) {
        IO.println("O telefone " + telefone + " já estava cadastrado para " + nome + ".");
    }
}

Set<String> telefonesDe(String nome) {
    return agenda.getOrDefault(nome, Set.of());
}

void listar() {
    for (var e : agenda.entrySet()) {
        IO.println(e.getKey() + ": " + String.join(", ", e.getValue()));
    }
}

void main() {
    adicionar("Bruno", "99999-1111");
    adicionar("Ana", "98888-2222");
    adicionar("Ana", "3333-4444");
    adicionar("Ana", "98888-2222");
    IO.println("Telefones da Ana: " + telefonesDe("Ana"));
    IO.println("Telefones do Caio: " + telefonesDe("Caio"));
    listar();
}
