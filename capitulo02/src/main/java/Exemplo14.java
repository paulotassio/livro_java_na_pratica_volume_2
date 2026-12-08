/*
 * Java na prática — Volume 2
 * Capítulo 2 — O Collections Framework
 * Seção 2.5 — Filas e pilhas: Queue e Deque
 */
void main() {
    Deque<String> historico = new ArrayDeque<>();
    String atual = "início";
    for (String pagina : List.of("notícias", "esportes", "tabela")) {
        historico.push(atual);
        atual = pagina;
        IO.println("Abriu " + atual);
    }
    IO.println("Histórico: " + historico);

    atual = historico.pop();
    IO.println("Voltar → " + atual);
    atual = historico.pop();
    IO.println("Voltar → " + atual);
}
