/*
 * Java na prática — Volume 2
 * Capítulo 1 — Genéricos
 * Gabarito — Questão 1
 */
class Contador<T> {
    private final Map<T, Integer> contagem = new LinkedHashMap<>();

    void registrar(T item) {
        contagem.put(item, contagem.getOrDefault(item, 0) + 1);
    }

    int quantas(T item) {
        return contagem.getOrDefault(item, 0);
    }

    int total() {
        int soma = 0;
        for (int n : contagem.values()) {
            soma += n;
        }
        return soma;
    }
}

void main() {
    Contador<String> votos = new Contador<>();
    for (String voto : List.of("sim", "não", "sim", "sim", "não")) {
        votos.registrar(voto);
    }
    IO.println("Sim: " + votos.quantas("sim"));
    IO.println("Não: " + votos.quantas("não"));
    IO.println("Nulo: " + votos.quantas("nulo"));
    IO.println("Total: " + votos.total());
}
