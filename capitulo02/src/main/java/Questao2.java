/*
 * Java na prática — Volume 2
 * Capítulo 2 — O Collections Framework
 * Gabarito — Questão 2
 */
void main() {
    String texto = "java é legal e java é útil e java é atual";
    Map<String, Integer> contagem = new HashMap<>();
    for (String palavra : texto.split(" ")) {
        contagem.merge(palavra, 1, Integer::sum);
    }

    List<Map.Entry<String, Integer>> entradas = new ArrayList<>(contagem.entrySet());
    entradas.sort(Map.Entry.<String, Integer>comparingByValue().reversed()
            .thenComparing(Map.Entry.comparingByKey()));

    for (var e : entradas) {
        IO.println(e.getKey() + ": " + e.getValue());
    }
}
