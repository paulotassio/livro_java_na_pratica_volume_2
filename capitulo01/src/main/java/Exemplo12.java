/*
 * Java na prática — Volume 2
 * Capítulo 1 — Genéricos
 * Seção 1.5 — Tipos limitados: extends
 */
<T extends Number> double media(List<T> numeros) {
    double soma = 0;
    for (T n : numeros) {
        soma += n.doubleValue();
    }
    return soma / numeros.size();
}

void main() {
    IO.println(media(List.of(7, 8, 10)));
    IO.println(media(List.of(2.5, 3.5)));
}
