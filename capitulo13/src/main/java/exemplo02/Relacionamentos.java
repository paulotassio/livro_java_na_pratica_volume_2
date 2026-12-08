/*
 * Java na prática — Volume 2
 * Capítulo 13 — Mapeamento objeto-relacional com JPA e Hibernate
 * Seção 13.7 — Relacionamentos
 * No livro: arquivo Relacionamentos.java
 */
package exemplo02;

import module java.base;

// No livro, este programa aparece no formato compacto. Aqui ele está dentro de uma classe
// porque usa as outras classes do pacote (um arquivo compacto não pode ter package).
public class Relacionamentos {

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

        fabrica.runInTransaction(em -> {
            List<Turma> turmas = em.createQuery(
                    "select distinct t from Turma t left join fetch t.alunos order by t.nome", Turma.class)
                    .getResultList();
            for (Turma t : turmas) {
                IO.println(t.getNome() + " — " + t.getProfessor() + ": "
                        + t.getAlunos().stream().map(Aluno::getNome).toList());
            }

            List<Aluno> daHelena = em.createQuery(
                    "select a from Aluno a where a.turma.professor = :prof", Aluno.class)
                    .setParameter("prof", "Profa. Helena")
                    .getResultList();
            IO.println("Alunos da Profa. Helena: " + daHelena.stream().map(Aluno::getNome).toList());
        });
        JPA.fechar();
    }
}
