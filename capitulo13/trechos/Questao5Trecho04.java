/*
 * Java na prática — Volume 2
 * Capítulo 13 — Mapeamento objeto-relacional com JPA e Hibernate
 * Gabarito — Questão 5
 * Trecho citado no texto do livro: não é um programa completo.
 */
public Optional<Usuario> autenticar(String login, String senha) {
    return fabrica.callInTransaction(em -> em.createQuery(
                    "select u from Usuario u where u.login = :login", Usuario.class)
            .setParameter("login", login)
            .getResultStream()
            .filter(u -> u.confereSenha(senha))
            .findFirst());
}
