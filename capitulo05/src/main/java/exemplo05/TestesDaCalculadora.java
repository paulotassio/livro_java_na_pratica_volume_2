/*
 * Java na prática — Volume 2
 * Capítulo 5 — Anotações e reflexão
 * Seção 5.5 — Chamando métodos pela reflexão: um executor de testes
 * No livro: arquivo TestesDaCalculadora.java
 */
package exemplo05;

public class TestesDaCalculadora {

    private final Calculadora calc = new Calculadora();

    private void conferir(Object esperado, Object obtido) {
        if (!esperado.equals(obtido)) {
            throw new AssertionError("esperado " + esperado + ", mas veio " + obtido);
        }
    }

    @Teste
    public void somaDeDoisPositivos() {
        conferir(5, calc.somar(2, 3));
    }

    @Teste
    public void somaComNegativo() {
        conferir(-1, calc.somar(2, -3));
    }

    @Teste
    public void mediaComCasasDecimais() {
        conferir(2.5, calc.media(2, 3));
    }

    @Teste
    public void divisaoPorZero() {
        calc.dividir(1, 0);
    }

    public void auxiliarSemAnotacao() {
        throw new IllegalStateException("este método não deveria ser executado");
    }
}
