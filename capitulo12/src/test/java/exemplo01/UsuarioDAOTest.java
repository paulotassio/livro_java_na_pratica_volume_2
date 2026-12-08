/*
 * Java na prática — Volume 2
 * Capítulo 12 — DAO e MVC: um cadastro completo com JavaFX
 * Seção 12.5 — O DAO
 * No livro: arquivo UsuarioDAOTest.java
 */
package exemplo01;

import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UsuarioDAOTest {

    private final UsuarioDAO dao = new UsuarioDAO();

    @BeforeEach
    void bancoNovo() throws Exception {
        Files.deleteIfExists(Path.of("teste.db"));
        Conexao.usarBanco("teste.db");
        Conexao.prepararBanco();
    }

    private Usuario bruno() {
        return new Usuario(0, "Bruno Lima", "bruno", Sexo.MASCULINO, EstadoCivil.CASADO, "Natal");
    }

    @Test
    void bancoNovoTemSoOAdministrador() {
        assertEquals(1, dao.listar().size());
        assertEquals("admin", dao.listar().getFirst().login());
    }

    @Test
    void inclusaoGeraIdELeDeVolta() {
        Usuario incluido = dao.incluir(bruno(), "segredo1");
        assertTrue(incluido.id() > 0);
        assertEquals(incluido, dao.buscarPorId(incluido.id()).orElseThrow());
    }

    @Test
    void loginRepetidoERecusado() {
        dao.incluir(bruno(), "segredo1");
        DAOException erro = assertThrows(DAOException.class, () -> dao.incluir(bruno(), "outra123"));
        assertEquals("Já existe um usuário com esse login.", erro.getMessage());
    }

    @Test
    void autenticacaoConfereASenha() {
        dao.incluir(bruno(), "segredo1");
        assertTrue(dao.autenticar("bruno", "segredo1").isPresent());
        assertTrue(dao.autenticar("bruno", "errada").isEmpty());
        assertTrue(dao.autenticar("ninguem", "segredo1").isEmpty());
    }

    @Test
    void alteracaoEExclusao() {
        Usuario u = dao.incluir(bruno(), "segredo1");
        dao.alterar(new Usuario(u.id(), "Bruno L. Lima", "bruno", Sexo.MASCULINO, EstadoCivil.DIVORCIADO, "Natal"));
        assertEquals(EstadoCivil.DIVORCIADO, dao.buscarPorId(u.id()).orElseThrow().estadoCivil());
        assertTrue(dao.excluir(u.id()));
        assertFalse(dao.excluir(u.id()));
    }

    @Test
    void senhaCurtaERecusadaAntesDeIrAoBanco() {
        assertThrows(IllegalArgumentException.class, () -> dao.incluir(bruno(), "123"));
        assertEquals(1, dao.listar().size());
    }
}
