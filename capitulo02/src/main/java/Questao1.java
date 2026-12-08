/*
 * Java na prática — Volume 2
 * Capítulo 2 — O Collections Framework
 * Gabarito — Questão 1
 * Valores digitados no exemplo do livro: Carla | ana | Bruno | Ana | carla | Davi | (Enter)
 */
void main() {
    Set<String> nomes = new TreeSet<>();
    while (true) {
        String nome = IO.readln("Nome (Enter para terminar): ").strip();
        if (nome.isEmpty()) {
            break;
        }
        nomes.add(nome.substring(0, 1).toUpperCase() + nome.substring(1).toLowerCase());
    }
    IO.println(nomes.size() + " nomes diferentes: " + nomes);
}
