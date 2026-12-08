/*
 * Java na prática — Volume 2
 * Capítulo 17 — Consumindo serviços da web com HttpClient
 * Gabarito — Questão 3
 * No livro: arquivo ConsultaCepTest.java
 */
package questao1;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ConsultaCepTest {

    private static HttpServer servidor;
    private static ConsultaCep consulta;

    @BeforeAll
    static void iniciarServidor() throws Exception {
        servidor = HttpServer.create(new InetSocketAddress("localhost", 0), 0);
        servidor.createContext("/ws/", troca -> {
            String caminho = troca.getRequestURI().getPath();
            int codigo = 200;
            String json;
            if (caminho.contains("01001000")) {
                json = """
                        {"cep": "01001-000", "logradouro": "Praça da Sé", "bairro": "Sé",
                         "localidade": "São Paulo", "uf": "SP"}""";
            } else if (caminho.contains("50000000")) {
                codigo = 500;
                json = "{}";
            } else {
                json = "{\"erro\": \"true\"}";
            }
            byte[] bytes = json.getBytes(StandardCharsets.UTF_8);
            troca.sendResponseHeaders(codigo, bytes.length);
            try (var corpo = troca.getResponseBody()) {
                corpo.write(bytes);
            }
        });
        servidor.start();
        consulta = new ConsultaCep("http://localhost:" + servidor.getAddress().getPort() + "/ws/");
    }

    @AfterAll
    static void pararServidor() {
        servidor.stop(0);
    }

    @Test
    void cepEncontrado() throws Exception {
        Endereco e = consulta.buscar("01001-000").orElseThrow();
        assertEquals("São Paulo", e.cidade());
        assertEquals("", e.complemento());
    }

    @Test
    void cepNaoEncontrado() throws Exception {
        assertTrue(consulta.buscar("99999-999").isEmpty());
    }

    @Test
    void formatoInvalidoNemChegaAoServidor() {
        assertThrows(IllegalArgumentException.class, () -> consulta.buscar("123"));
    }

    @Test
    void erroDoServidor() {
        assertThrows(IllegalStateException.class, () -> consulta.buscar("50000-000"));
    }
}
