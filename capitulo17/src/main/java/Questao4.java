/*
 * Java na prática — Volume 2
 * Capítulo 17 — Consumindo serviços da web com HttpClient
 * Gabarito — Questão 4
 */
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

void responder(HttpExchange troca, int codigo, String json) throws IOException {
    byte[] bytes = json.getBytes(StandardCharsets.UTF_8);
    troca.getResponseHeaders().add("Content-Type", "application/json; charset=utf-8");
    troca.sendResponseHeaders(codigo, bytes.length);
    try (var corpo = troca.getResponseBody()) {
        corpo.write(bytes);
    }
}

void main() throws Exception {
    HttpServer servidor = HttpServer.create(new InetSocketAddress("localhost", 8080), 0);
    servidor.createContext("/hora", troca -> {
        LocalDateTime agora = LocalDateTime.now().withNano(0);
        responder(troca, 200, "{\"hora\": \"%s\", \"data\": \"%s\"}".formatted(agora.toLocalTime(), agora.toLocalDate()));
    });
    servidor.createContext("/soma", troca -> {
        Map<String, String> parametros = new HashMap<>();
        String consulta = troca.getRequestURI().getQuery();
        if (consulta != null) {
            for (String par : consulta.split("&")) {
                String[] p = par.split("=", 2);
                parametros.put(p[0], p.length > 1 ? p[1] : "");
            }
        }
        try {
            double soma = Double.parseDouble(parametros.get("a")) + Double.parseDouble(parametros.get("b"));
            responder(troca, 200, "{\"soma\": \"" + soma + "\"}");
        } catch (NullPointerException | NumberFormatException e) {
            responder(troca, 400, "{\"erro\": \"use /soma?a=numero&b=numero\"}");
        }
    });
    servidor.start();

    HttpClient cliente = HttpClient.newHttpClient();
    for (String caminho : List.of("/soma?a=2&b=3", "/soma?a=dois", "/hora")) {
        HttpResponse<String> r = cliente.send(
                HttpRequest.newBuilder(URI.create("http://localhost:8080" + caminho)).build(),
                HttpResponse.BodyHandlers.ofString());
        String corpo = caminho.equals("/hora") ? "(hora atual)" : r.body();
        IO.println(caminho + " → " + r.statusCode() + " " + corpo);
    }
    servidor.stop(0);
}
