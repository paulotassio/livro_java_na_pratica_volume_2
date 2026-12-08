/*
 * Java na prática — Volume 2
 * Capítulo 4 — Streams e Optional
 * Seção 4.8 — Exemplo completo: relatório de vendas
 */
record Venda(LocalDate data, String vendedor, String produto, int quantidade, double precoUnitario) {
    double total() {
        return quantidade * precoUnitario;
    }

    static Venda deCsv(String linha) {
        String[] c = linha.split(";");
        return new Venda(LocalDate.parse(c[0]), c[1], c[2],
                Integer.parseInt(c[3]), Double.parseDouble(c[4]));
    }
}

void main() {
    String csv = """
            2026-03-02;Ana;notebook;1;3500.00
            2026-03-02;Bruno;mouse;4;45.90
            2026-03-03;Ana;teclado;2;129.90
            2026-03-05;Carla;notebook;2;3500.00
            2026-03-05;Bruno;monitor;1;899.00
            2026-03-06;Ana;mouse;3;45.90
            """;

    List<Venda> vendas = csv.lines().map(Venda::deCsv).toList();

    double faturamento = vendas.stream().mapToDouble(Venda::total).sum();
    IO.println("Faturamento: R$ %,.2f em %d vendas".formatted(faturamento, vendas.size()));

    IO.println("\nPor vendedor:");
    vendas.stream()
            .collect(Collectors.groupingBy(Venda::vendedor, Collectors.summingDouble(Venda::total)))
            .entrySet().stream()
            .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
            .forEach(e -> IO.println("  %-6s R$ %,10.2f".formatted(e.getKey(), e.getValue())));

    IO.println("\nUnidades por produto:");
    vendas.stream()
            .collect(Collectors.groupingBy(Venda::produto, TreeMap::new,
                    Collectors.summingInt(Venda::quantidade)))
            .forEach((p, q) -> IO.println("  " + p + ": " + q));

    vendas.stream()
            .max(Comparator.comparingDouble(Venda::total))
            .ifPresent(v -> IO.println("\nMaior venda: %s, %s em %s".formatted(
                    v.vendedor(), v.produto(), v.data().format(DateTimeFormatter.ofPattern("dd/MM")))));
}
