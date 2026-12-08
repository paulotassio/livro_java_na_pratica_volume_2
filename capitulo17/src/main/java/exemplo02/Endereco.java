/*
 * Java na prática — Volume 2
 * Capítulo 17 — Consumindo serviços da web com HttpClient
 * Seção 17.8 — Uma tela de consulta de CEP
 * No livro: arquivo Endereco.java
 */
package exemplo02;

import java.util.Map;

public record Endereco(String cep, String logradouro, String complemento, String bairro,
                       String cidade, String uf, String ddd) {

    static Endereco de(Map<String, String> c) {
        return new Endereco(c.get("cep"), c.get("logradouro"), c.getOrDefault("complemento", ""),
                c.get("bairro"), c.get("localidade"), c.get("uf"), c.getOrDefault("ddd", ""));
    }

    public String formatado() {
        String linha1 = logradouro + (complemento.isBlank() ? "" : " (" + complemento + ")");
        return "%s%n%s — %s/%s — CEP %s".formatted(linha1, bairro, cidade, uf, cep);
    }
}
