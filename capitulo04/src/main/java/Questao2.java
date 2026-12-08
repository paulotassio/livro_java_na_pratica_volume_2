/*
 * Java na prática — Volume 2
 * Capítulo 4 — Streams e Optional
 * Gabarito — Questão 2
 */
void main() {
    List<String> palavras = List.of("casa", "carro", "bola", "abacate", "cachorro", "boné");
    Map<Character, List<String>> porLetra = palavras.stream()
            .collect(Collectors.groupingBy(p -> p.charAt(0), TreeMap::new, Collectors.toList()));
    porLetra.forEach((letra, lista) ->
            IO.println(letra + " (" + lista.size() + "): " + String.join(", ", lista)));
}
