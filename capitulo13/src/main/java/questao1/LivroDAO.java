/*
 * Java na prática — Volume 2
 * Capítulo 13 — Mapeamento objeto-relacional com JPA e Hibernate
 * Gabarito — Questão 1
 * No livro: arquivo LivroDAO.java
 */
package questao1;

import jakarta.persistence.EntityManagerFactory;
import java.util.List;
import java.util.Optional;

public class LivroDAO {

    private final EntityManagerFactory fabrica = JPA.fabrica();

    public void incluir(Livro livro) {
        fabrica.runInTransaction(em -> em.persist(livro));
    }

    public List<Livro> listar() {
        return fabrica.callInTransaction(em ->
                em.createQuery("select l from Livro l order by l.titulo", Livro.class).getResultList());
    }

    public List<Livro> buscarPorAutor(String trecho) {
        return fabrica.callInTransaction(em -> em.createQuery(
                        "select l from Livro l where lower(l.autor) like :t order by l.ano", Livro.class)
                .setParameter("t", "%" + trecho.toLowerCase() + "%")
                .getResultList());
    }

    public Optional<Livro> maisAntigo() {
        return fabrica.callInTransaction(em -> em.createQuery(
                        "select l from Livro l order by l.ano", Livro.class)
                .setMaxResults(1)
                .getResultStream()
                .findFirst());
    }
}
