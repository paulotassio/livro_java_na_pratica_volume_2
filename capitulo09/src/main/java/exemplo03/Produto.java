/*
 * Java na prática — Volume 2
 * Capítulo 9 — Diálogos, várias janelas, tabelas e estilos
 * Seção 9.6 — Exemplo completo: controle de estoque
 * No livro: arquivo Produto.java
 */
package exemplo03;

public record Produto(String codigo, String nome, int quantidade, double preco) {

    public Produto {
        if (!codigo.matches("[A-Z]{2}\\d{3}")) {
            throw new IllegalArgumentException("O código deve ter duas letras maiúsculas e três números, como AB123.");
        }
        if (nome.isBlank()) {
            throw new IllegalArgumentException("Informe o nome do produto.");
        }
        if (quantidade < 0) {
            throw new IllegalArgumentException("A quantidade não pode ser negativa.");
        }
        if (preco <= 0) {
            throw new IllegalArgumentException("O preço deve ser maior que zero.");
        }
        nome = nome.strip();
    }

    public double valorTotal() {
        return quantidade * preco;
    }
}
