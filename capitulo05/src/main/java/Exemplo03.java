/*
 * Java na prática — Volume 2
 * Capítulo 5 — Anotações e reflexão
 * Seção 5.3 — Reflexão: o programa examinando a si mesmo
 */
record Produto(String nome, double preco) {
    static final String MOEDA = "BRL";

    double comDesconto(double percentual) {
        return preco * (1 - percentual / 100);
    }
}

void main() throws Exception {
    Class<?> c1 = Produto.class;
    Class<?> c2 = new Produto("Café", 18.5).getClass();
    Class<?> c3 = Class.forName("java.time.LocalDate");

    IO.println(c1.getSimpleName() + " " + (c1 == c2) + " " + c3.getName());
    IO.println("É um record? " + c1.isRecord());
    IO.println("Superclasse de LocalDate: " + c3.getSuperclass().getSimpleName());
    IO.println("Interfaces de LocalDate: " + Arrays.stream(c3.getInterfaces()).map(Class::getSimpleName).toList());

    IO.println("Atributos de Produto:");
    for (Field f : c1.getDeclaredFields()) {
        IO.println("  " + Modifier.toString(f.getModifiers()) + " " + f.getType().getSimpleName() + " " + f.getName());
    }

    IO.println("Métodos de Produto:");
    Arrays.stream(c1.getDeclaredMethods())
            .map(m -> m.getName() + "(" + m.getParameterCount() + " parâmetro(s))")
            .sorted()
            .forEach(m -> IO.println("  " + m));
}
