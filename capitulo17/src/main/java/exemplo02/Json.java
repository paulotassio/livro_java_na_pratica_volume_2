/*
 * Java na prática — Volume 2
 * Capítulo 17 — Consumindo serviços da web com HttpClient
 * Seção 17.8 — Uma tela de consulta de CEP
 * No livro: arquivo Json.java
 */
package exemplo02;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class Json {

    private static final Pattern PAR = Pattern.compile("\"(\\w+)\"\\s*:\\s*\"((?:[^\"\\\\]|\\\\.)*)\"");

    private Json() {
    }

    public static Map<String, String> lerObjetoPlano(String json) {
        Map<String, String> campos = new LinkedHashMap<>();
        Matcher m = PAR.matcher(json);
        while (m.find()) {
            campos.put(m.group(1), m.group(2).replace("\\\"", "\"").replace("\\\\", "\\"));
        }
        return campos;
    }
}
