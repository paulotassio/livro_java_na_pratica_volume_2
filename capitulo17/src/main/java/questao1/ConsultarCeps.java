/*
 * Java na prática — Volume 2
 * Capítulo 17 — Consumindo serviços da web com HttpClient
 * Gabarito — Questão 1
 * No livro: arquivo ConsultarCeps.java
 */
package questao1;

import module java.base;
import java.io.IOException;

// No livro, este programa aparece no formato compacto. Aqui ele está dentro de uma classe
// porque usa as outras classes do pacote (um arquivo compacto não pode ter package).
public class ConsultarCeps {

    void main() throws InterruptedException {
        ConsultaCep consulta = new ConsultaCep();
        while (true) {
            String cep = IO.readln("CEP (Enter para sair): ").strip();
            if (cep.isEmpty()) {
                break;
            }
            try {
                consulta.buscar(cep).ifPresentOrElse(
                        e -> IO.println(e.formatado()),
                        () -> IO.println("CEP não encontrado."));
            } catch (IllegalArgumentException e) {
                IO.println("CEP inválido: digite 8 números, com ou sem traço.");
            } catch (IllegalStateException | IOException e) {
                IO.println("Não foi possível consultar o serviço agora. Tente mais tarde.");
            }
        }
    }
}
