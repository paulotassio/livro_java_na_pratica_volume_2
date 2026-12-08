/*
 * Java na prática — Volume 2
 * Capítulo 1 — Genéricos
 * Seção 1.2 — Criando uma classe genérica
 */
void main() {
    Caixa<int> caixa = new Caixa<>();
}

class Caixa<T> {
    T conteudo;
}
