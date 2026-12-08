/*
 * Java na prática — Volume 2
 * Capítulo 4 — Streams e Optional
 * Seção 4.4 — Operações terminais
 */
record Aluno(String nome, String turma, double nota) {
}

void main() {
    List<Aluno> alunos = List.of(
            new Aluno("Ana", "1A", 8.5), new Aluno("Bruno", "1B", 5.0),
            new Aluno("Carla", "1A", 9.5), new Aluno("Davi", "1C", 6.5));

    long aprovados = alunos.stream().filter(a -> a.nota() >= 6).count();
    IO.println("Aprovados: " + aprovados);

    IO.println("Alguém tirou 10? " + alunos.stream().anyMatch(a -> a.nota() == 10));
    IO.println("Todos passaram? " + alunos.stream().allMatch(a -> a.nota() >= 6));
    IO.println("Ninguém zerou? " + alunos.stream().noneMatch(a -> a.nota() == 0));

    Optional<Aluno> melhor = alunos.stream().max(Comparator.comparingDouble(Aluno::nota));
    IO.println("Melhor: " + melhor.get().nome());

    Optional<Aluno> primeiroDaC = alunos.stream().filter(a -> a.turma().equals("1C")).findFirst();
    IO.println("Primeiro da 1C: " + primeiroDaC.map(Aluno::nome).orElse("ninguém"));
}
