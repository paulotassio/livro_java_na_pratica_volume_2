/*
 * Java na prática — Volume 2
 * Capítulo 2 — O Collections Framework
 * Seção 2.3 — Conjuntos: Set
 */
record Cidade(String nome, String uf) {
}

void main() {
    Set<Cidade> cidades = new HashSet<>();
    cidades.add(new Cidade("Recife", "PE"));
    cidades.add(new Cidade("Recife", "PE"));
    cidades.add(new Cidade("Natal", "RN"));
    IO.println(cidades.size() + " cidades");
    IO.println(cidades.contains(new Cidade("Natal", "RN")));
}
