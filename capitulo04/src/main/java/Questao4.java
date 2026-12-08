/*
 * Java na prática — Volume 2
 * Capítulo 4 — Streams e Optional
 * Gabarito — Questão 4
 */
void main() {
    String texto = "Em terra de cego quem tem um olho é rei e o rei manda na terra";
    Arrays.stream(texto.toLowerCase().split(" "))
            .collect(Collectors.groupingBy(p -> p, Collectors.counting()))
            .entrySet().stream()
            .sorted(Map.Entry.<String, Long>comparingByValue().reversed()
                    .thenComparing(Map.Entry.comparingByKey()))
            .limit(3)
            .forEach(e -> IO.println(e.getKey() + ": " + e.getValue()));
}
