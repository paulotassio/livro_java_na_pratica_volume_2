/*
 * Java na prática — Volume 2
 * Capítulo 17 — Consumindo serviços da web com HttpClient
 * Seção 17.8 — Uma tela de consulta de CEP
 * No livro: arquivo ConsultaCep.java
 */
package exemplo02;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class ConsultaCep {

    public static final String VIACEP = "https://viacep.com.br/ws/";

    private final HttpClient cliente = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(5))
            .build();
    private final String endereco;

    public ConsultaCep() {
        this(VIACEP);
    }

    public ConsultaCep(String endereco) {
        this.endereco = endereco;
    }

    public static String limpar(String cep) {
        String digitos = cep.replaceAll("[^0-9]", "");
        if (digitos.length() != 8) {
            throw new IllegalArgumentException("O CEP deve ter 8 dígitos: " + cep);
        }
        return digitos;
    }

    private HttpRequest requisicao(String cep) {
        return HttpRequest.newBuilder(URI.create(endereco + limpar(cep) + "/json/"))
                .timeout(Duration.ofSeconds(10))
                .header("Accept", "application/json")
                .build();
    }

    private Optional<Endereco> interpretar(HttpResponse<String> resposta) {
        if (resposta.statusCode() != 200) {
            throw new IllegalStateException("O serviço respondeu com o código " + resposta.statusCode());
        }
        Map<String, String> campos = Json.lerObjetoPlano(resposta.body());
        if (campos.containsKey("erro") || resposta.body().contains("\"erro\": true")) {
            return Optional.empty();
        }
        return Optional.of(Endereco.de(campos));
    }

    public Optional<Endereco> buscar(String cep) throws IOException, InterruptedException {
        return interpretar(cliente.send(requisicao(cep), HttpResponse.BodyHandlers.ofString()));
    }

    public CompletableFuture<Optional<Endereco>> buscarAssincrono(String cep) {
        return cliente.sendAsync(requisicao(cep), HttpResponse.BodyHandlers.ofString())
                .thenApply(this::interpretar);
    }
}
