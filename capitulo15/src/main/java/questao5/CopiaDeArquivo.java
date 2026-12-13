package questao5;

import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.swing.SwingWorker;

public class CopiaDeArquivo extends SwingWorker<Void, Void> {

    private final Path origem;
    private final Path destino;

    public CopiaDeArquivo(Path origem, Path destino) {
        this.origem = origem;
        this.destino = destino;
    }

    @Override
    protected Void doInBackground() throws Exception {
        long total = Files.size(origem);
        long copiados = 0;
        byte[] bloco = new byte[64 * 1024];
        try (InputStream entrada = Files.newInputStream(origem);
             OutputStream saida = Files.newOutputStream(destino)) {
            int lidos;
            while ((lidos = entrada.read(bloco)) > 0) {
                if (isCancelled()) {
                    break;
                }
                saida.write(bloco, 0, lidos);
                copiados += lidos;
                setProgress((int) (100 * copiados / total));
            }
        }
        if (isCancelled()) {
            Files.deleteIfExists(destino);
        }
        return null;
    }
}
