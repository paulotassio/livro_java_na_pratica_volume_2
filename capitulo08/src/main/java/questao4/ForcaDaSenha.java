package questao4;

public class ForcaDaSenha {

    public static String avaliar(String senha) {
        if (senha.length() < 8) {
            return "fraca";
        }
        boolean temLetra = false, temNumero = false, temSimbolo = false;
        for (char c : senha.toCharArray()) {
            if (Character.isLetter(c)) {
                temLetra = true;
            } else if (Character.isDigit(c)) {
                temNumero = true;
            } else if (!Character.isWhitespace(c)) {
                temSimbolo = true;
            }
        }
        return temLetra && temNumero && temSimbolo ? "forte" : "média";
    }
}
