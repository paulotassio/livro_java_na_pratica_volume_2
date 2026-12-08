/*
 * Java na prática — Volume 2
 * Capítulo 4 — Streams e Optional
 * Gabarito — Questão 5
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
    var formato = DateTimeFormatter.ofPattern("dd/MM");

    vendas.stream()
            .collect(Collectors.groupingBy(Venda::data, TreeMap::new, Collectors.summingDouble(Venda::total)))
            .forEach((d, t) -> IO.println(d.format(formato) + ": R$ %,.2f".formatted(t)));

    vendas.stream()
            .collect(Collectors.groupingBy(Venda::produto, Collectors.summingInt(Venda::quantidade)))
            .entrySet().stream()
            .max(Map.Entry.comparingByValue())
            .ifPresent(e -> IO.println("Mais vendido: " + e.getKey() + " (" + e.getValue() + " unidades)"));

    List<String> vendedoresDeNotebook = vendas.stream()
            .filter(v -> v.produto().equals("notebook"))
            .map(Venda::vendedor)
            .distinct()
            .toList();
    IO.println("Venderam notebook: " + vendedoresDeNotebook);
}
