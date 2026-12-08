/*
 * Java na prática — Volume 2
 * Capítulo 2 — O Collections Framework
 * Gabarito — Questão 5
 */
record Pedido(String codigo, double valor) {
}

void main() {
    Queue<Pedido> pedidos = new PriorityQueue<>(
            Comparator.comparingDouble(Pedido::valor).reversed());
    pedidos.offer(new Pedido("P1", 120.00));
    pedidos.offer(new Pedido("P2", 45.50));
    pedidos.offer(new Pedido("P3", 310.00));
    pedidos.offer(new Pedido("P4", 89.90));

    while (!pedidos.isEmpty()) {
        Pedido p = pedidos.poll();
        IO.println(p.codigo() + " — R$ %.2f".formatted(p.valor()));
    }
}
