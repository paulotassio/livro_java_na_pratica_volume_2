/*
 * Java na prática — Volume 2
 * Capítulo 13 — Mapeamento objeto-relacional com JPA e Hibernate
 * Seção 13.5 — Gravando, buscando, alterando e excluindo
 * No livro: arquivo CrudJPA.java
 */
package exemplo01;

import module java.base;

// No livro, este programa aparece no formato compacto. Aqui ele está dentro de uma classe
// porque usa as outras classes do pacote (um arquivo compacto não pode ter package).
public class CrudJPA {

    void main() {
        var fabrica = JPA.fabrica();

        fabrica.runInTransaction(em -> {
            em.persist(new Aluno("Ana Souza", "1A", 8.5));
            em.persist(new Aluno("Bruno Lima", "1B", 6.0));
            em.persist(new Aluno("Carla Dias", "1A", 9.5));
        });

        Aluno bruno = fabrica.callInTransaction(em -> em.find(Aluno.class, 2));
        IO.println("Encontrado: " + bruno);

        fabrica.runInTransaction(em -> {
            Aluno a = em.find(Aluno.class, 2);
            a.setNota(7.0);
        });
        IO.println("Depois da alteração: " + fabrica.callInTransaction(em -> em.find(Aluno.class, 2)));

        fabrica.runInTransaction(em -> em.remove(em.find(Aluno.class, 3)));
        IO.println("O aluno 3 existe? " + (fabrica.callInTransaction(em -> em.find(Aluno.class, 3)) != null));

        JPA.fechar();
    }
}
