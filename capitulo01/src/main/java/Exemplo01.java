/*
 * Java na prática — Volume 2
 * Capítulo 1 — Genéricos
 * Seção 1.1 — O problema que os genéricos resolvem
 */
void main() {
    List lista = new ArrayList();
    lista.add("Ana");
    lista.add("Bruno");
    lista.add(42);
    for (Object item : lista) {
        String nome = (String) item;
        IO.println(nome.toUpperCase());
    }
}
