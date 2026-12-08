/*
 * Java na prática — Volume 2
 * Capítulo 5 — Anotações e reflexão
 * Gabarito — Questão 5
 * No livro: arquivo Comando.java
 */
package questao5;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface Comando {
    String nome();

    String descricao();
}
