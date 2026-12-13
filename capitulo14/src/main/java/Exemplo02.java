/*
 * Java na prática — Volume 2
 * Capítulo 14 — Threads
 * Seção 14.2 — Criando threads
 */
void contar(String quem, int pausa) {
    for (int i = 1; i <= 3; i++) {
        IO.println(quem + ": " + i);
        try {
            Thread.sleep(pausa);
        } catch (InterruptedException e) {
            return;
        }
    }
}

void main() throws InterruptedException {
    Thread tartaruga = new Thread(() -> contar("Tartaruga", 300));
    Thread lebre = new Thread(() -> contar("Lebre", 140));
    tartaruga.start();
    Thread.sleep(50);
    lebre.start();

    tartaruga.join();
    lebre.join();
    IO.println("Fim da corrida");
}
