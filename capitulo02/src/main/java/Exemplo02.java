/*
 * Java na prática — Volume 2
 * Capítulo 2 — O Collections Framework
 * Seção 2.2 — Listas: ArrayList e LinkedList
 */
void main() {
    List<Integer> notas = new ArrayList<>(List.of(8, 4, 10, 5, 7, 3));
    Iterator<Integer> it = notas.iterator();
    while (it.hasNext()) {
        int nota = it.next();
        if (nota < 6) {
            it.remove();
        }
    }
    IO.println("Notas aprovadas: " + notas);
}
