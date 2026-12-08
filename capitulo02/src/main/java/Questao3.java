/*
 * Java na prática — Volume 2
 * Capítulo 2 — O Collections Framework
 * Gabarito — Questão 3
 */
boolean balanceada(String expressao) {
    Deque<Character> pilha = new ArrayDeque<>();
    for (char c : expressao.toCharArray()) {
        if (c == '(' || c == '[' || c == '{') {
            pilha.push(c);
        } else if (c == ')' || c == ']' || c == '}') {
            if (pilha.isEmpty()) {
                return false;
            }
            char abertura = pilha.pop();
            boolean par = (abertura == '(' && c == ')')
                    || (abertura == '[' && c == ']')
                    || (abertura == '{' && c == '}');
            if (!par) {
                return false;
            }
        }
    }
    return pilha.isEmpty();
}

void main() {
    for (String e : List.of("(a + b) * [c - {d / e}]", "(a + b]", "((a)")) {
        IO.println(e + " → " + (balanceada(e) ? "balanceada" : "não balanceada"));
    }
}
