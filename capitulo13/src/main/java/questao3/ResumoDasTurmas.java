/*
 * Java na prática — Volume 2
 * Capítulo 13 — Mapeamento objeto-relacional com JPA e Hibernate
 * Gabarito — Questão 3
 * No livro: arquivo ResumoDasTurmas.java
 */
package questao3;

import module java.base;

// No livro, este programa aparece no formato compacto. Aqui ele está dentro de uma classe
// porque usa as outras classes do pacote (um arquivo compacto não pode ter package).
public class ResumoDasTurmas {

    record ResumoDaTurma(String turma, String professor, long alunos, double maiorNota) {
    }

    void main() {
        var fabrica = JPA.fabrica();
        fabrica.runInTransaction(em -> {
            Turma a = new Turma("1A", "Prof. Marcos");
            a.matricular(new Aluno("Ana Souza", 8.5));
            a.matricular(new Aluno("Carla Dias", 9.5));
            Turma b = new Turma("1B", "Profa. Helena");
            b.matricular(new Aluno("Bruno Lima", 6.0));
            em.persist(a);
            em.persist(b);
        });

        fabrica.callInTransaction(em -> em.createQuery("""
                        select new ResumoDaTurma(t.nome, t.professor, count(a), max(a.nota))
                        from Turma t join t.alunos a
                        group by t.nome, t.professor
                        order by t.nome""", ResumoDaTurma.class).getResultList())
                .forEach(IO::println);
        JPA.fechar();
    }
}
