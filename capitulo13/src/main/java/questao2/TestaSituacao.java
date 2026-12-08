/*
 * Java na prática — Volume 2
 * Capítulo 13 — Mapeamento objeto-relacional com JPA e Hibernate
 * Gabarito — Questão 2
 * No livro: arquivo TestaSituacao.java
 */
package questao2;

import module java.base;

// No livro, este programa aparece no formato compacto. Aqui ele está dentro de uma classe
// porque usa as outras classes do pacote (um arquivo compacto não pode ter package).
public class TestaSituacao {

    void main() {
        var fabrica = JPA.fabrica();
        fabrica.runInTransaction(em -> em.persist(new Aluno("Ana", 5.5)));
        IO.println(fabrica.callInTransaction(em -> em.find(Aluno.class, 1)).getSituacao());
        JPA.fechar();
    }
}
