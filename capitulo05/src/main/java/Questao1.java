/*
 * Java na prática — Volume 2
 * Capítulo 5 — Anotações e reflexão
 * Gabarito — Questão 1
 */
record Ponto(int x, int y) {
}

void descrever(Class<?> c) {
    Class<?> superclasse = c.getSuperclass();
    IO.println(c.getSimpleName() + " (superclasse: "
            + (superclasse == null ? "nenhuma" : superclasse.getSimpleName()) + ")");
    IO.println("  atributos: " + c.getDeclaredFields().length
            + ", métodos: " + c.getDeclaredMethods().length
            + ", construtores: " + c.getDeclaredConstructors().length);
}

void main() {
    descrever(String.class);
    descrever(ArrayList.class);
    descrever(Ponto.class);
}
