/*
 * Java na prática — Volume 2
 * Capítulo 2 — O Collections Framework
 * Seção 2.1 — Visão geral
 */
void main() {
    List<String> fixa = List.of("PE", "PB", "RN");
    List<String> alteravel = new ArrayList<>(fixa);
    alteravel.add("CE");
    IO.println(alteravel);

    Set<String> cores = Set.of("azul", "verde");
    IO.println(cores.contains("azul"));

    fixa.add("AL");
}
