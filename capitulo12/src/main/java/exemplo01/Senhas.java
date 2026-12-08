/*
 * Java na prática — Volume 2
 * Capítulo 12 — DAO e MVC: um cadastro completo com JavaFX
 * Seção 12.3 — O modelo
 * No livro: arquivo Senhas.java
 */
package exemplo01;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.HexFormat;

public final class Senhas {

    private static final SecureRandom ALEATORIO = new SecureRandom();

    private Senhas() {
    }

    public static String novoSal() {
        byte[] sal = new byte[16];
        ALEATORIO.nextBytes(sal);
        return HexFormat.of().formatHex(sal);
    }

    public static String resumo(String senha, String sal) {
        try {
            MessageDigest sha = MessageDigest.getInstance("SHA-256");
            byte[] bytes = sha.digest((sal + senha).getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(bytes);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

    public static void validar(String senha) {
        if (senha == null || senha.length() < 6) {
            throw new IllegalArgumentException("A senha deve ter pelo menos 6 caracteres.");
        }
    }
}
