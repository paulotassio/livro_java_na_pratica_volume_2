/*
 * Java na prática — Volume 2
 * Capítulo 13 — Mapeamento objeto-relacional com JPA e Hibernate
 * Seção 13.8 — Um DAO com JPA
 * No livro: arquivo AlunoDAO.java
 */
package exemplo03;

import jakarta.persistence.EntityManagerFactory;
import java.util.List;
import java.util.Optional;

public class AlunoDAO {

    private final EntityManagerFactory fabrica = JPA.fabrica();

    public Aluno incluir(Aluno aluno) {
        fabrica.runInTransaction(em -> em.persist(aluno));
        return aluno;
    }

    public Aluno alterar(Aluno aluno) {
        return fabrica.callInTransaction(em -> em.merge(aluno));
    }

    public boolean excluir(int id) {
        return fabrica.callInTransaction(em -> {
            Aluno a = em.find(Aluno.class, id);
            if (a == null) {
                return false;
            }
            em.remove(a);
            return true;
        });
    }

    public Optional<Aluno> buscarPorId(int id) {
        return Optional.ofNullable(fabrica.callInTransaction(em -> em.find(Aluno.class, id)));
    }

    public List<Aluno> listar() {
        return fabrica.callInTransaction(em ->
                em.createQuery("select a from Aluno a order by a.nome", Aluno.class).getResultList());
    }

    public List<Aluno> daTurma(String turma) {
        return fabrica.callInTransaction(em ->
                em.createQuery("select a from Aluno a where a.turma = :t order by a.nome", Aluno.class)
                        .setParameter("t", turma)
                        .getResultList());
    }
}
