/*
 * Java na prática — Volume 2
 * Capítulo 17 — Consumindo serviços da web com HttpClient
 * Seção 17.6 — Testando com um servidor HTTP local
 * No livro: arquivo TesteConsultaCep.java
 */
package exemplo01;

import module java.base;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

// No livro, este programa aparece no formato compacto. Aqui ele está dentro de uma classe
// porque usa as outras classes do pacote (um arquivo compacto não pode ter package).
public class TesteConsultaCep {

    void main() throws Exception {
        HttpServer servidor = HttpServer.create(new InetSocketAddress("localhost", 0), 0);
        servidor.createContext("/ws/", troca -> {
            String caminho = troca.getRequestURI().getPath();
            String json = caminho.contains("01001000")
                    ? """
                      {"cep": "01001-000", "logradouro": "Praça da Sé", "complemento": "lado ímpar",
                       "bairro": "Sé", "localidade": "São Paulo", "uf": "SP", "ddd": "11"}"""
                    : """
                      {"erro": "true"}""";
            byte[] bytes = json.getBytes(StandardCharsets.UTF_8);
            troca.getResponseHeaders().add("Content-Type", "application/json; charset=utf-8");
            troca.sendResponseHeaders(200, bytes.length);
            try (var corpo = troca.getResponseBody()) {
                corpo.write(bytes);
            }
        });
        servidor.start();

        String endereco = "http://localhost:" + servidor.getAddress().getPort() + "/ws/";
        ConsultaCep consulta = new ConsultaCep(endereco);
        IO.println(consulta.buscar("01001-000").map(Endereco::formatado).orElse("não encontrado"));
        IO.println(consulta.buscar("99999999").map(Endereco::formatado).orElse("não encontrado"));
        IO.println(consulta.buscarAssincrono("01001000").join().map(Endereco::cidade).orElse("?"));
        try {
            consulta.buscar("12.345");
        } catch (IllegalArgumentException e) {
            IO.println(e.getMessage());
        }
        servidor.stop(0);
    }
}
