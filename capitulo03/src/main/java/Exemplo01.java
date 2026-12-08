/*
 * Java na prática — Volume 2
 * Capítulo 3 — Lambdas e interfaces funcionais
 * Seção 3.1 — Passando comportamento como parâmetro
 */
record Produto(String nome, String categoria, double preco) {
}

interface Criterio {
    boolean aceita(Produto p);
}

List<Produto> filtrar(List<Produto> produtos, Criterio criterio) {
    List<Produto> resultado = new ArrayList<>();
    for (Produto p : produtos) {
        if (criterio.aceita(p)) {
            resultado.add(p);
        }
    }
    return resultado;
}

void main() {
    List<Produto> produtos = List.of(
            new Produto("Arroz", "mercearia", 7.90),
            new Produto("Sabão", "limpeza", 12.90),
            new Produto("Detergente", "limpeza", 2.99),
            new Produto("Café", "mercearia", 18.50));

    Criterio baratos = new Criterio() {
        @Override
        public boolean aceita(Produto p) {
            return p.preco() <= 10;
        }
    };
    IO.println(filtrar(produtos, baratos));
}
