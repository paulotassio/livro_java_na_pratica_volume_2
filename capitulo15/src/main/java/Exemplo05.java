/*
 * Java na prática — Volume 2
 * Capítulo 15 — Sincronização e concorrência moderna
 * Seção 15.3 — Variáveis atômicas e coleções concorrentes
 */
void main() throws InterruptedException {
    List<String> textos = List.of(
            "o sol nasce para todos", "todos os dias o sol volta",
            "a lua e o sol", "o mar e a lua");
    Map<String, Integer> contagem = new ConcurrentHashMap<>();

    List<Thread> threads = new ArrayList<>();
    for (String texto : textos) {
        threads.add(Thread.ofVirtual().start(() -> {
            for (String palavra : texto.split(" ")) {
                contagem.merge(palavra, 1, Integer::sum);
            }
        }));
    }
    for (Thread t : threads) {
        t.join();
    }
    IO.println(new TreeMap<>(contagem));
}
