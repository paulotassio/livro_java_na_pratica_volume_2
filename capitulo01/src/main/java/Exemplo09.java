/*
 * Java na prática — Volume 2
 * Capítulo 1 — Genéricos
 * Seção 1.4 — Métodos genéricos
 */
<T> void trocar(T[] vetor, int i, int j) {
    T temporario = vetor[i];
    vetor[i] = vetor[j];
    vetor[j] = temporario;
}

void main() {
    String[] nomes = {"Ana", "Bruno", "Carla"};
    trocar(nomes, 0, 2);
    IO.println(Arrays.toString(nomes));

    Double[] precos = {9.9, 4.5};
    trocar(precos, 0, 1);
    IO.println(Arrays.toString(precos));
}
