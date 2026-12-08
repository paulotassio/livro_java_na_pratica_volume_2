/*
 * Java na prática — Volume 2
 * Capítulo 1 — Genéricos
 * Seção 1.5 — Tipos limitados: extends
 */
record Aluno(String nome, double media) implements Comparable<Aluno> {
    @Override
    public int compareTo(Aluno outro) {
        return Double.compare(this.media, outro.media);
    }
}

<T extends Comparable<T>> T maior(List<T> lista) {
    T resposta = lista.getFirst();
    for (T item : lista) {
        if (item.compareTo(resposta) > 0) {
            resposta = item;
        }
    }
    return resposta;
}

void main() {
    var turma = List.of(new Aluno("Ana", 8.5), new Aluno("Bruno", 9.2), new Aluno("Carla", 7.8));
    IO.println("Melhor média: " + maior(turma));
}
