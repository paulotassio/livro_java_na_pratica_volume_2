/*
 * Java na prática — Volume 2
 * Capítulo 5 — Anotações e reflexão
 * Seção 5.2 — Criando as suas anotações
 * Trecho citado no texto do livro: não é um programa completo.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface Faixa {
    int min() default 0;
    int max();
}
