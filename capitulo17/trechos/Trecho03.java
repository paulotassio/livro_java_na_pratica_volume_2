/*
 * Java na prática — Volume 2
 * Capítulo 17 — Consumindo serviços da web com HttpClient
 * Seção 17.5 — Enviando dados: POST
 * Trecho citado no texto do livro: não é um programa completo.
 */
String json = """
        {"cliente": "Ana Souza", "produto": "Café", "quantidade": 2}""";
HttpRequest requisicao = HttpRequest.newBuilder(URI.create("https://api.loja.com.br/pedidos"))
        .header("Content-Type", "application/json")
        .POST(HttpRequest.BodyPublishers.ofString(json))
        .build();
HttpResponse<String> resposta = cliente.send(requisicao, HttpResponse.BodyHandlers.ofString());
if (resposta.statusCode() == 201) {
    IO.println("Pedido criado: " + resposta.body());
}
