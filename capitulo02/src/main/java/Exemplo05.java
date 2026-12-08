/*
 * Java na prática — Volume 2
 * Capítulo 2 — O Collections Framework
 * Seção 2.3 — Conjuntos: Set
 */
void main() {
    Set<String> turmaA = new TreeSet<>(Set.of("Ana", "Bruno", "Carla", "Davi"));
    Set<String> turmaB = new TreeSet<>(Set.of("Carla", "Davi", "Elaine"));

    Set<String> uniao = new TreeSet<>(turmaA);
    uniao.addAll(turmaB);

    Set<String> nasDuas = new TreeSet<>(turmaA);
    nasDuas.retainAll(turmaB);

    Set<String> soNaA = new TreeSet<>(turmaA);
    soNaA.removeAll(turmaB);

    IO.println("Todos os alunos: " + uniao);
    IO.println("Nas duas turmas: " + nasDuas);
    IO.println("Só na turma A:   " + soNaA);
}
