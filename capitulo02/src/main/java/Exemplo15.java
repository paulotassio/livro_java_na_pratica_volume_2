/*
 * Java na prática — Volume 2
 * Capítulo 2 — O Collections Framework
 * Seção 2.5 — Filas e pilhas: Queue e Deque
 */
record Paciente(String nome, int gravidade) implements Comparable<Paciente> {
    @Override
    public int compareTo(Paciente outro) {
        return Integer.compare(gravidade, outro.gravidade);
    }
}

void main() {
    Queue<Paciente> triagem = new PriorityQueue<>();
    triagem.offer(new Paciente("Ana", 3));
    triagem.offer(new Paciente("Bruno", 1));
    triagem.offer(new Paciente("Carla", 4));
    triagem.offer(new Paciente("Davi", 2));

    while (!triagem.isEmpty()) {
        Paciente p = triagem.poll();
        IO.println("Atendendo " + p.nome() + " (gravidade " + p.gravidade() + ")");
    }
}
