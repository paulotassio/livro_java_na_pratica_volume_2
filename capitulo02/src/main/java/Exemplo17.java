/*
 * Java na prática — Volume 2
 * Capítulo 2 — O Collections Framework
 * Seção 2.6 — Comparator e a classe Collections
 */
void main() {
    List<Integer> numeros = new ArrayList<>(List.of(4, 9, 2, 9, 7, 9, 1));
    IO.println("Maior: " + Collections.max(numeros) + "; menor: " + Collections.min(numeros));
    IO.println("Quantos 9? " + Collections.frequency(numeros, 9));

    Collections.sort(numeros);
    IO.println("Ordenada: " + numeros);
    IO.println("Posição do 7: " + Collections.binarySearch(numeros, 7));

    Collections.swap(numeros, 0, numeros.size() - 1);
    IO.println("Trocando as pontas: " + numeros);

    List<Integer> somenteLeitura = Collections.unmodifiableList(numeros);
    IO.println("Visão somente leitura: " + somenteLeitura);
}
