/*
 * Java na prática — Volume 2
 * Capítulo 4 — Streams e Optional
 * Seção 4.3 — Operações intermediárias
 */
record Aluno(String nome, String turma, double nota) {
}

List<Aluno> turma() {
    return List.of(
            new Aluno("Ana", "1A", 8.5), new Aluno("Bruno", "1B", 5.0),
            new Aluno("Carla", "1A", 9.5), new Aluno("Davi", "1C", 6.5),
            new Aluno("Elaine", "1B", 7.0), new Aluno("Fábio", "1A", 4.0),
            new Aluno("Gabi", "1C", 9.0));
}

void main() {
    IO.println("Aprovados, da maior para a menor nota:");
    turma().stream()
            .filter(a -> a.nota() >= 6)
            .sorted(Comparator.comparingDouble(Aluno::nota).reversed())
            .map(a -> a.nome() + " (" + a.nota() + ")")
            .forEach(IO::println);

    IO.println("Turmas: " + turma().stream().map(Aluno::turma).distinct().sorted().toList());
    IO.println("Os 3 primeiros em ordem alfabética: "
            + turma().stream().map(Aluno::nome).sorted().limit(3).toList());
}
