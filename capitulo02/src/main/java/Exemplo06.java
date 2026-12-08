/*
 * Java na prática — Volume 2
 * Capítulo 2 — O Collections Framework
 * Seção 2.3 — Conjuntos: Set
 */
void main() {
    TreeSet<Integer> horarios = new TreeSet<>(List.of(8, 10, 14, 16, 19));
    IO.println("Primeiro: " + horarios.first() + "; último: " + horarios.last());
    IO.println("Próximo a partir das 11h: " + horarios.ceiling(11));
    IO.println("Anterior às 11h: " + horarios.floor(11));
    IO.println("Antes das 14h: " + horarios.headSet(14));
    IO.println("Das 14h em diante: " + horarios.tailSet(14));
}
