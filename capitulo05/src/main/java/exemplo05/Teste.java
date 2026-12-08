/*
 * Java na prática — Volume 2
 * Capítulo 5 — Anotações e reflexão
 * Seção 5.5 — Chamando métodos pela reflexão: um executor de testes
 * No livro: arquivo Teste.java
 */
package exemplo05;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface Teste {
}
