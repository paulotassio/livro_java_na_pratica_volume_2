/*
 * Java na prática — Volume 2
 * Capítulo 2 — O Collections Framework
 * Seção 2.3 — Conjuntos: Set
 */
class Cidade {
    private final String nome;
    private final String uf;

    Cidade(String nome, String uf) {
        this.nome = nome;
        this.uf = uf;
    }

    @Override
    public String toString() {
        return nome + "/" + uf;
    }
}

void main() {
    Set<Cidade> cidades = new HashSet<>();
    cidades.add(new Cidade("Recife", "PE"));
    cidades.add(new Cidade("Recife", "PE"));
    IO.println(cidades.size() + " cidades: " + cidades);
}
