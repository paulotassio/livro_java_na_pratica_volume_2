/*
 * Java na prática — Volume 2
 * Capítulo 1 — Genéricos
 * Seção 1.2 — Criando uma classe genérica
 */
class Caixa<T> {
    private T conteudo;

    void guardar(T item) {
        conteudo = item;
    }

    T abrir() {
        return conteudo;
    }

    boolean vazia() {
        return conteudo == null;
    }
}

void main() {
    Caixa<String> bilhete = new Caixa<>();
    bilhete.guardar("Parabéns!");
    IO.println(bilhete.abrir().toUpperCase());

    Caixa<Integer> moedas = new Caixa<>();
    IO.println("Vazia? " + moedas.vazia());
    moedas.guardar(25);
    int total = moedas.abrir() * 4;
    IO.println("Total: " + total);
}
