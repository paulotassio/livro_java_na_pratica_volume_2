/*
 * Java na prática — Volume 2
 * Capítulo 6 — Testes automatizados com JUnit
 * Gabarito — Questão 2
 * No livro: arquivo Senha.java
 */
package questao2;

public class Senha {

    public static boolean forte(String senha) {
        return senha.length() >= 8
                && senha.chars().anyMatch(Character::isUpperCase)
                && senha.chars().anyMatch(Character::isLowerCase)
                && senha.chars().anyMatch(Character::isDigit);
    }
}
