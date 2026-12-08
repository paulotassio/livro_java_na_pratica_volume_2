/*
 * Java na prática — Volume 2
 * Capítulo 6 — Testes automatizados com JUnit
 * Seção 6.6 — Preparando cada teste: @BeforeEach e o ciclo de vida
 * No livro: arquivo ContaBancariaTest.java
 */
package exemplo01;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Conta bancária")
class ContaBancariaTest {

    private ContaBancaria conta;

    @BeforeEach
    void criarConta() {
        conta = new ContaBancaria("Ana", 100.0);
    }

    @Test
    @DisplayName("um depósito aumenta o saldo")
    void depositoAumentaOSaldo() {
        conta.depositar(50.0);
        assertEquals(150.0, conta.getSaldo());
    }

    @Test
    @DisplayName("um saque diminui o saldo")
    void saqueDiminuiOSaldo() {
        conta.sacar(30.0);
        assertEquals(70.0, conta.getSaldo());
    }

    @Test
    @DisplayName("depósitos com centavos somam corretamente")
    void depositosComCentavos() {
        ContaBancaria vazia = new ContaBancaria("Bruno", 0.0);
        vazia.depositar(0.10);
        vazia.depositar(0.20);
        assertEquals(0.30, vazia.getSaldo(), 0.001);
    }

    @Test
    @DisplayName("não é possível sacar mais que o saldo")
    void saqueMaiorQueOSaldoLancaExcecao() {
        IllegalStateException erro = assertThrows(IllegalStateException.class, () -> conta.sacar(150.0));
        assertEquals("Saldo insuficiente.", erro.getMessage());
        assertEquals(100.0, conta.getSaldo(), "o saldo não pode mudar quando o saque falha");
    }

    @Test
    @DisplayName("depósitos de valor zero ou negativo são recusados")
    void depositoInvalidoLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> conta.depositar(0));
        assertThrows(IllegalArgumentException.class, () -> conta.depositar(-10));
    }

    @Test
    @DisplayName("uma transferência move o valor entre as contas")
    void transferenciaMoveOValorEntreAsContas() {
        ContaBancaria destino = new ContaBancaria("Bruno", 20.0);
        conta.transferir(30.0, destino);
        assertAll(
                () -> assertEquals(70.0, conta.getSaldo()),
                () -> assertEquals(50.0, destino.getSaldo()));
    }

    @Test
    @DisplayName("uma transferência sem saldo não altera nenhuma das contas")
    void transferenciaSemSaldoNaoAlteraAsContas() {
        ContaBancaria destino = new ContaBancaria("Bruno", 20.0);
        assertThrows(IllegalStateException.class, () -> conta.transferir(500.0, destino));
        assertAll(
                () -> assertEquals(100.0, conta.getSaldo()),
                () -> assertEquals(20.0, destino.getSaldo()));
    }

    @Test
    @DisplayName("não é possível criar uma conta sem titular")
    void contaSemTitularLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> new ContaBancaria("  ", 10.0));
        assertThrows(IllegalArgumentException.class, () -> new ContaBancaria(null, 10.0));
    }
}
