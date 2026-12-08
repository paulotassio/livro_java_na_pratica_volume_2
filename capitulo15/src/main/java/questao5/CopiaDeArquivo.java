/*
 * Java na prática — Volume 2
 * Capítulo 15 — Sincronização e concorrência moderna
 * Gabarito — Questão 5
 * No livro: arquivo CopiaDeArquivo.java
 */
package questao5;

import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import javafx.concurrent.Task;

public class CopiaDeArquivo extends Task<Void> {

    private final Path origem;
    private final Path destino;

    public CopiaDeArquivo(Path origem, Path destino) {
        this.origem = origem;
        this.destino = destino;
    }

    @Override
    protected Void call() throws Exception {
        long total = Files.size(origem);
        long copiados = 0;
        byte[] bloco = new byte[64 * 1024];
        try (InputStream entrada = Files.newInputStream(origem);
             OutputStream saida = Files.newOutputStream(destino)) {
            int lidos;
            while ((lidos = entrada.read(bloco)) > 0) {
                if (isCancelled()) {
                    updateMessage("Cópia cancelada.");
                    break;
                }
                saida.write(bloco, 0, lidos);
                copiados += lidos;
                updateProgress(copiados, total);
                updateMessage("%.0f%% copiado".formatted(100.0 * copiados / total));
            }
        }
        if (isCancelled()) {
            Files.deleteIfExists(destino);
        }
        return null;
    }
}
