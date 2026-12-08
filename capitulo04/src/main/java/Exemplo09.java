/*
 * Java na prática — Volume 2
 * Capítulo 4 — Streams e Optional
 * Seção 4.6 — Coletores: agrupando e resumindo
 */
record Aluno(String nome, String turma, double nota) {
}

void main() {
    List<Aluno> alunos = List.of(
            new Aluno("Ana", "1A", 8.5), new Aluno("Bruno", "1B", 5.0),
            new Aluno("Carla", "1A", 9.5), new Aluno("Davi", "1C", 6.5),
            new Aluno("Elaine", "1B", 7.0), new Aluno("Fábio", "1A", 4.0),
            new Aluno("Gabi", "1C", 9.0));

    String nomes = alunos.stream().map(Aluno::nome).collect(Collectors.joining(", ", "[", "]"));
    IO.println(nomes);

    Map<String, List<Aluno>> porTurma = alunos.stream()
            .collect(Collectors.groupingBy(Aluno::turma, TreeMap::new, Collectors.toList()));
    porTurma.forEach((t, lista) -> IO.println(t + ": " + lista.size() + " aluno(s)"));

    Map<String, Double> mediaPorTurma = alunos.stream()
            .collect(Collectors.groupingBy(Aluno::turma, TreeMap::new,
                    Collectors.averagingDouble(Aluno::nota)));
    mediaPorTurma.forEach((t, m) -> IO.println("Média da %s: %.2f".formatted(t, m)));

    Map<Boolean, List<String>> situacao = alunos.stream()
            .collect(Collectors.partitioningBy(a -> a.nota() >= 6,
                    Collectors.mapping(Aluno::nome, Collectors.toList())));
    IO.println("Aprovados: " + situacao.get(true));
    IO.println("Reprovados: " + situacao.get(false));

    Map<String, Double> notaDe = alunos.stream().collect(Collectors.toMap(Aluno::nome, Aluno::nota));
    IO.println("Nota da Gabi: " + notaDe.get("Gabi"));
}
