/*
 * Java na prática — Volume 2
 * Capítulo 12 — DAO e MVC: um cadastro completo com banco de dados
 * Gabarito — Questão 1
 * Trecho citado no texto do livro: não é um programa completo.
 */
@Test
void pesquisaPorNomeOuLogin() {
    dao.incluir(bruno(), "segredo1");
    dao.incluir(new Usuario(0, "Carla Dias", "carla.d", Sexo.FEMININO, EstadoCivil.SOLTEIRO, "Natal"), "segredo2");
    assertEquals(List.of("Bruno Lima"), dao.pesquisar("lima").stream().map(Usuario::nome).toList());
    assertEquals(2, dao.pesquisar("a.d").size() + dao.pesquisar("brun").size());
    assertTrue(dao.pesquisar("zzz").isEmpty());
}
