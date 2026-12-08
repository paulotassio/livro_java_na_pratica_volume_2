/*
 * Java na prática — Volume 2
 * Capítulo 1 — Genéricos
 * Seção 1.6 — Curingas: ?, extends e super
 */
void preencher(List<? super Integer> destino, int quantidade) {
    for (int i = 1; i <= quantidade; i++) {
        destino.add(i * 10);
    }
}

void main() {
    List<Number> numeros = new ArrayList<>();
    preencher(numeros, 3);
    numeros.add(0.5);
    IO.println(numeros);

    List<Object> coisas = new ArrayList<>(List.of("início"));
    preencher(coisas, 2);
    IO.println(coisas);
}
