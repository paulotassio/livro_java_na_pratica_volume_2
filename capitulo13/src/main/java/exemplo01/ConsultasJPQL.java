/*
 * Java na prática — Volume 2
 * Capítulo 13 — Mapeamento objeto-relacional com JPA e Hibernate
 * Seção 13.6 — Consultas com JPQL
 * No livro: arquivo ConsultasJPQL.java
 */
package exemplo01;

import module java.base;

// No livro, este programa aparece no formato compacto. Aqui ele está dentro de uma classe
// porque usa as outras classes do pacote (um arquivo compacto não pode ter package).
public class ConsultasJPQL {

    record ResumoTurma(String turma, long alunos, double media) {
    }

    void main() {
        var fabrica = JPA.fabrica();
        fabrica.runInTransaction(em -> {
            em.persist(new Aluno("Ana Souza", "1A", 8.5));
            em.persist(new Aluno("Bruno Lima", "1B", 6.0));
            em.persist(new Aluno("Carla Dias", "1A", 9.5));
            em.persist(new Aluno("Davi Rocha", "1B", 4.5));
            em.persist(new Aluno("Elaine Costa", "1C", 7.5));
        });

        fabrica.runInTransaction(em -> {
            List<Aluno> aprovados = em.createQuery(
                            "select a from Aluno a where a.nota >= :minima order by a.nota desc", Aluno.class)
                    .setParameter("minima", 7.0)
                    .getResultList();
            IO.println("Aprovados: " + aprovados.stream().map(Aluno::getNome).toList());

            Aluno melhor = em.createQuery("select a from Aluno a order by a.nota desc", Aluno.class)
                    .setMaxResults(1)
                    .getSingleResult();
            IO.println("Melhor nota: " + melhor);

            long total = em.createQuery("select count(a) from Aluno a", Long.class).getSingleResult();
            IO.println("Total de alunos: " + total);

            List<ResumoTurma> resumo = em.createQuery("""
                            select new ResumoTurma(a.turma, count(a), avg(a.nota))
                            from Aluno a group by a.turma order by a.turma""", ResumoTurma.class)
                    .getResultList();
            resumo.forEach(r -> IO.println("%s: %d aluno(s), média %.2f".formatted(r.turma(), r.alunos(), r.media())));
        });
        JPA.fechar();
    }
}
