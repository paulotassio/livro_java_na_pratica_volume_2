/*
 * Java na prática — Volume 2
 * Capítulo 2 — O Collections Framework
 * Seção 2.4 — Mapas: Map
 */
void main() {
    String frase = "o rato roeu a roupa do rei de roma e o rei riu";
    Map<String, Integer> contagem = new TreeMap<>();
    for (String palavra : frase.split(" ")) {
        contagem.merge(palavra, 1, Integer::sum);
    }
    IO.println(contagem);
}
