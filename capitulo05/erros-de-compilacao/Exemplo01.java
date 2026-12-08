/*
 * Java na prática — Volume 2
 * Capítulo 5 — Anotações e reflexão
 * Seção 5.1 — O que são anotações
 */
class Produto {
    String nome = "Café";

    @Override
    public String tostring() {
        return "Produto: " + nome;
    }
}

void main() {
    IO.println(new Produto());
}
