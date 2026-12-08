/*
 * Java na prática — Volume 2
 * Capítulo 17 — Consumindo serviços da web com HttpClient
 * Seção 17.4 — Requisições assíncronas
 * Trecho citado no texto do livro: não é um programa completo.
 */
ConsultaCep consulta = new ConsultaCep();
List<String> ceps = List.of("01001-000", "20040-020", "70040-010");
List<CompletableFuture<Optional<Endereco>>> pedidos = ceps.stream()
        .map(consulta::buscarAssincrono)
        .toList();
CompletableFuture.allOf(pedidos.toArray(new CompletableFuture[0])).join();
pedidos.forEach(p -> p.join().ifPresent(e -> IO.println(e.cidade() + "/" + e.uf() + ": " + e.logradouro())));
