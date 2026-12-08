/*
 * Java na prática — Volume 2
 * Capítulo 1 — Genéricos
 * Seção 1.3 — Vários parâmetros de tipo e records genéricos
 */
record Par<A, B>(A primeiro, B segundo) {
}

void main() {
    Par<String, Integer> aluno = new Par<>("Ana", 9);
    Par<String, Double> produto = new Par<>("Café", 18.5);

    IO.println(aluno.primeiro() + " tirou " + aluno.segundo());
    IO.println(produto);

    int nota = aluno.segundo();
    IO.println("Aprovada? " + (nota >= 6));
}
