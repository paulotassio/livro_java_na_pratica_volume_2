/*
 * Java na prática — Volume 2
 * Capítulo 5 — Anotações e reflexão
 * Gabarito — Questão 2
 * No livro: arquivo Validador.java
 */
package questao2;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class Validador {

    public static List<String> validar(Object objeto) {
        List<String> erros = new ArrayList<>();
        for (Field campo : objeto.getClass().getDeclaredFields()) {
            campo.setAccessible(true);
            Object valor;
            try {
                valor = campo.get(objeto);
            } catch (IllegalAccessException e) {
                throw new IllegalStateException("Não consegui ler " + campo.getName(), e);
            }

            Tamanho tamanho = campo.getAnnotation(Tamanho.class);
            if (tamanho != null && valor instanceof String s
                    && (s.length() < tamanho.min() || s.length() > tamanho.max())) {
                erros.add(campo.getName() + ": deve ter de " + tamanho.min() + " a " + tamanho.max()
                        + " caracteres (tem " + s.length() + ")");
            }
        }
        return erros;
    }
}
