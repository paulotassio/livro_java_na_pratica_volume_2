/*
 * Java na prática — Volume 2
 * Capítulo 15 — Sincronização e concorrência moderna
 * Seção 15.3 — Variáveis atômicas e coleções concorrentes
 */
void main() throws InterruptedException {
    BlockingQueue<String> fila = new ArrayBlockingQueue<>(2);
    String fim = "FIM";

    Thread produtor = Thread.ofPlatform().start(() -> {
        try {
            for (String pedido : List.of("pizza", "suco", "salada", "sopa")) {
                fila.put(pedido);
                IO.println("Pedido recebido: " + pedido);
            }
            fila.put(fim);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    });

    Thread consumidor = Thread.ofPlatform().start(() -> {
        try {
            while (true) {
                String pedido = fila.take();
                if (pedido.equals(fim)) {
                    break;
                }
                Thread.sleep(100);
                IO.println("    Pedido pronto: " + pedido);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    });

    produtor.join();
    consumidor.join();
    IO.println("Cozinha fechada.");
}
