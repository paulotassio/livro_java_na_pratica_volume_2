/*
 * Java na prática — Volume 2
 * Capítulo 2 — O Collections Framework
 * Seção 2.5 — Filas e pilhas: Queue e Deque
 */
void main() {
    Queue<String> atendimento = new ArrayDeque<>();
    atendimento.offer("Ana");
    atendimento.offer("Bruno");
    atendimento.offer("Carla");

    IO.println("Próximo: " + atendimento.peek());
    while (!atendimento.isEmpty()) {
        IO.println("Atendendo " + atendimento.poll() + "; aguardando: " + atendimento);
    }
    IO.println("Fila vazia: " + atendimento.poll());
}
