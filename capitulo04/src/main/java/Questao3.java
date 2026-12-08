/*
 * Java na prática — Volume 2
 * Capítulo 4 — Streams e Optional
 * Gabarito — Questão 3
 */
Map<String, String> emails = Map.of("Ana", "ana@escola.edu.br", "Bruno", "bruno@email.com");

Optional<String> emailDe(String nome) {
    return Optional.ofNullable(emails.get(nome));
}

void main() {
    for (String nome : List.of("Ana", "Carla")) {
        String dominio = emailDe(nome)
                .map(e -> e.substring(e.indexOf('@') + 1))
                .orElse("sem e-mail");
        IO.println(nome + ": " + dominio);
    }
}
