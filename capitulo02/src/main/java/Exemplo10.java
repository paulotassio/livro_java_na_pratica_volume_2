/*
 * Java na prática — Volume 2
 * Capítulo 2 — O Collections Framework
 * Seção 2.4 — Mapas: Map
 */
void main() {
    Map<String, Double> precos = new TreeMap<>();
    precos.put("café", 18.50);
    precos.put("arroz", 7.90);
    precos.put("feijão", 9.40);

    IO.println("Produtos: " + precos.keySet());

    double soma = 0;
    for (double preco : precos.values()) {
        soma += preco;
    }
    IO.println("Soma dos preços: %.2f".formatted(soma));

    for (Map.Entry<String, Double> e : precos.entrySet()) {
        IO.println("%-8s R$ %6.2f".formatted(e.getKey(), e.getValue()));
    }
}
