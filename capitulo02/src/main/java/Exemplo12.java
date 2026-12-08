/*
 * Java na prática — Volume 2
 * Capítulo 2 — O Collections Framework
 * Seção 2.4 — Mapas: Map
 */
record Aluno(String nome, String turma) {
}

void main() {
    List<Aluno> alunos = List.of(
            new Aluno("Ana", "1A"), new Aluno("Bruno", "1B"),
            new Aluno("Carla", "1A"), new Aluno("Davi", "1C"),
            new Aluno("Elaine", "1B"));

    Map<String, List<String>> porTurma = new TreeMap<>();
    for (Aluno a : alunos) {
        porTurma.computeIfAbsent(a.turma(), t -> new ArrayList<>()).add(a.nome());
    }

    for (var e : porTurma.entrySet()) {
        IO.println(e.getKey() + ": " + e.getValue());
    }
}
