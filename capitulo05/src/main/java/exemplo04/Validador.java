/*
 * Java na prática — Volume 2
 * Capítulo 5 — Anotações e reflexão
 * Seção 5.4 — Lendo anotações: um validador
 * No livro: arquivo Validador.java
 */
package exemplo04;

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

            NaoVazio naoVazio = campo.getAnnotation(NaoVazio.class);
            if (naoVazio != null && (valor == null || valor.toString().isBlank())) {
                erros.add(campo.getName() + ": " + naoVazio.mensagem());
            }

            Faixa faixa = campo.getAnnotation(Faixa.class);
            if (faixa != null && valor instanceof Integer n && (n < faixa.min() || n > faixa.max())) {
                erros.add(campo.getName() + ": deve estar entre " + faixa.min() + " e " + faixa.max()
                        + " (valor: " + n + ")");
            }
        }
        return erros;
    }
}
