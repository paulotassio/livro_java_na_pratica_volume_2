/*
 * Java na prática — Volume 2
 * Capítulo 15 — Sincronização e concorrência moderna
 * Seção 15.6 — A classe Task do JavaFX: uma tela de abertura
 * No livro: arquivo Inicializacao.java
 */
package exemplo09;

import java.util.List;
import javafx.concurrent.Task;

public class Inicializacao extends Task<String> {

    private static final List<String> ETAPAS = List.of(
            "Carregando configurações...", "Abrindo o banco de dados...",
            "Verificando atualizações...", "Preparando as telas...");

    @Override
    protected String call() throws Exception {
        for (int i = 0; i < ETAPAS.size(); i++) {
            updateMessage(ETAPAS.get(i));
            updateProgress(i, ETAPAS.size());
            Thread.sleep(400);
        }
        updateProgress(ETAPAS.size(), ETAPAS.size());
        return "Sistema pronto";
    }
}
