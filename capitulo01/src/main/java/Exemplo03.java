/*
 * Java na prática — Volume 2
 * Capítulo 1 — Genéricos
 * Seção 1.1 — O problema que os genéricos resolvem
 */
void main() {
    List<String> lista = new ArrayList<>();
    lista.add("Ana");
    lista.add("Bruno");
    for (String nome : lista) {
        IO.println(nome.toUpperCase());
    }
}
