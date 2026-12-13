package exemplo01;

import java.util.List;
import javax.swing.SwingWorker;

public class Inicializacao extends SwingWorker<String, String> {

    private static final List<String> ETAPAS = List.of(
            "Carregando configurações...", "Abrindo o banco de dados...",
            "Verificando atualizações...", "Preparando as telas...");

    @Override
    protected String doInBackground() throws Exception {
        for (int i = 0; i < ETAPAS.size(); i++) {
            publish(ETAPAS.get(i));
            setProgress(i * 100 / ETAPAS.size());
            Thread.sleep(400);
        }
        setProgress(100);
        return "Sistema pronto";
    }

    @Override
    protected void process(List<String> mensagens) {
        firePropertyChange("mensagem", null, mensagens.getLast());
    }
}
