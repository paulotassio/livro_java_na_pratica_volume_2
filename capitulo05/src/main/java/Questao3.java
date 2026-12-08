/*
 * Java na prática — Volume 2
 * Capítulo 5 — Anotações e reflexão
 * Gabarito — Questão 3
 */
record Aluno(String nome, int idade, String turma) {
}

String paraTexto(Record r) {
    List<String> partes = new ArrayList<>();
    for (RecordComponent c : r.getClass().getRecordComponents()) {
        try {
            partes.add(c.getName() + ": " + c.getAccessor().invoke(r));
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(e);
        }
    }
    return String.join(" | ", partes);
}

void main() {
    IO.println(paraTexto(new Aluno("Ana", 17, "3A")));
}
