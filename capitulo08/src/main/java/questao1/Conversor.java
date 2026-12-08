/*
 * Java na prática — Volume 2
 * Capítulo 8 — FXML, Scene Builder e o padrão MVC
 * Gabarito — Questão 1
 * No livro: arquivo Conversor.java
 */
package questao1;

public class Conversor {

    public static double paraFahrenheit(double celsius) {
        return celsius * 9 / 5 + 32;
    }

    public static double paraCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }
}
