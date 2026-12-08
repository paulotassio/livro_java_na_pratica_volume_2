/*
 * Java na prática — Volume 2
 * Capítulo 17 — Consumindo serviços da web com HttpClient
 * Gabarito — Questão 2
 * No livro: arquivo BuscaInversa.java
 */
package questao1;

import module java.base;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

// No livro, este programa aparece no formato compacto. Aqui ele está dentro de uma classe
// porque usa as outras classes do pacote (um arquivo compacto não pode ter package).
public class BuscaInversa {

    String codificar(String texto) {
        return URLEncoder.encode(texto, StandardCharsets.UTF_8).replace("+", "%20");
    }

    void main() throws Exception {
        String uf = "PE", cidade = "Recife", rua = "Boa Viagem";
        String url = "https://viacep.com.br/ws/%s/%s/%s/json/".formatted(uf, codificar(cidade), codificar(rua));
        HttpResponse<String> resposta = HttpClient.newHttpClient().send(
                HttpRequest.newBuilder(URI.create(url)).build(), HttpResponse.BodyHandlers.ofString());

        Matcher objetos = Pattern.compile("\\{[^{}]*\\}").matcher(resposta.body());
        int total = 0;
        while (objetos.find()) {
            Map<String, String> campos = Json.lerObjetoPlano(objetos.group());
            IO.println(campos.get("cep") + "  " + campos.get("logradouro") + " " + campos.getOrDefault("complemento", ""));
            total++;
        }
        IO.println(total + " CEP(s) encontrado(s).");
    }
}
