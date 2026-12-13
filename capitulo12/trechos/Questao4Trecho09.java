/*
 * Java na prática — Volume 2
 * Capítulo 12 — DAO e MVC: um cadastro completo com banco de dados
 * Gabarito — Questão 4
 * Trecho citado no texto do livro: não é um programa completo.
 */
public interface Repositorio<T> {
    T incluir(T objeto, String senha);
    void alterar(T objeto);
    boolean excluir(int id);
    Optional<T> buscarPorId(int id);
    List<T> listar();
}
