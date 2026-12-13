/*
 * Java na prática — Volume 2
 * Capítulo 17 — Consumindo serviços da web com HttpClient
 * Seção 17.2 — Uma requisição GET
 * Trecho citado no texto do livro: não é um programa completo.
 */
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

void main() throws Exception {
    HttpClient cliente = HttpClient.newHttpClient();
    HttpRequest requisicao = HttpRequest.newBuilder(URI.create("https://viacep.com.br/ws/01001000/json/"))
            .GET()
            .build();
    HttpResponse<String> resposta = cliente.send(requisicao, HttpResponse.BodyHandlers.ofString());
    IO.println("Código: " + resposta.statusCode());
    IO.println(resposta.body());
}
