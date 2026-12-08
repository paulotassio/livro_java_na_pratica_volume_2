/*
 * Java na prática — Volume 2
 * Capítulo 4 — Streams e Optional
 * Seção 4.7 — Optional: lidando com a ausência de valor
 */
record Aluno(String nome, double nota) {
}

List<Aluno> alunos = List.of(new Aluno("Ana", 8.5), new Aluno("Bruno", 5.0));

Optional<Aluno> buscar(String nome) {
    return alunos.stream().filter(a -> a.nome().equalsIgnoreCase(nome)).findFirst();
}

void main() {
    Optional<Aluno> ana = buscar("ana");
    Optional<Aluno> zeca = buscar("Zeca");

    IO.println(ana.isPresent() + " " + zeca.isPresent() + " " + zeca.isEmpty());
    IO.println(ana.get().nota());

    IO.println(zeca.map(Aluno::nome).orElse("(não encontrado)"));
    IO.println(ana.map(Aluno::nota).filter(n -> n >= 6).isPresent() ? "Ana aprovada" : "Ana reprovada");

    buscar("Bruno").ifPresentOrElse(
            a -> IO.println("Encontrei " + a.nome() + " com nota " + a.nota()),
            () -> IO.println("Não encontrei."));

    try {
        Aluno a = zeca.orElseThrow(() -> new NoSuchElementException("Aluno Zeca não cadastrado"));
    } catch (NoSuchElementException e) {
        IO.println("Erro: " + e.getMessage());
    }
}
