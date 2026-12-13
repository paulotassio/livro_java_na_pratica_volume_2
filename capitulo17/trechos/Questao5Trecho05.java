/*
 * Java na prática — Volume 2
 * Capítulo 17 — Consumindo serviços da web com HttpClient
 * Gabarito — Questão 5
 * Trecho citado no texto do livro: não é um programa completo.
 */
private final DefaultListModel<String> historico = new DefaultListModel<>();
private final Map<String, Endereco> consultados = new LinkedHashMap<>();

public TelaCep() {
    initComponents();
    getRootPane().setDefaultButton(botaoBuscar);
    listaHistorico.setModel(historico);
}
