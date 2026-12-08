/*
 * Java na prática — Volume 2
 * Capítulo 6 — Testes automatizados com JUnit
 * Seção 6.7 — Testes parametrizados
 * No livro: arquivo Regras.java
 */
package exemplo02;

public class Regras {

    public static boolean bissexto(int ano) {
        return ano % 4 == 0 && (ano % 100 != 0 || ano % 400 == 0);
    }

    public static String situacao(double media, int faltas, int aulas) {
        if (faltas > aulas * 0.25) {
            return "reprovado por falta";
        }
        if (media >= 7) {
            return "aprovado";
        }
        return media >= 4 ? "recuperação" : "reprovado";
    }
}
