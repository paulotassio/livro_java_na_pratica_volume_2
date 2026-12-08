/*
 * Java na prática — Volume 2
 * Capítulo 1 — Genéricos
 * Seção 1.6 — Curingas: ?, extends e super
 */
void main() {
    List<Integer> inteiros = new ArrayList<>(List.of(1, 2, 3));
    List<Number> numeros = inteiros;
    numeros.add(4.5);
}
