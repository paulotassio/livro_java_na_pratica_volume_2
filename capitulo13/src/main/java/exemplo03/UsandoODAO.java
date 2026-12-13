/*
 * Java na prática — Volume 2
 * Capítulo 13 — Mapeamento objeto-relacional com JPA e Hibernate
 * Seção 13.8 — Um DAO com JPA
 * No livro: arquivo UsandoODAO.java
 */
package exemplo03;

import module java.base;

// No livro, este programa aparece no formato compacto. Aqui ele está dentro de uma classe
// porque usa as outras classes do pacote (um arquivo compacto não pode ter package).
public class UsandoODAO {

    void main() {
        AlunoDAO dao = new AlunoDAO();
        Aluno ana = dao.incluir(new Aluno("Ana Souza", "1A", 8.5));
        dao.incluir(new Aluno("Carla Dias", "1A", 9.5));
        dao.incluir(new Aluno("Bruno Lima", "1B", 6.0));
        IO.println("Ana recebeu o id " + ana.getId());

        ana.setNota(9.0);
        dao.alterar(ana);
        IO.println("Turma 1A: " + dao.daTurma("1A"));
        IO.println("Excluiu o 3? " + dao.excluir(3) + "; excluiu o 9? " + dao.excluir(9));
        IO.println("Todos: " + dao.listar());
        JPA.fechar();
    }
}
