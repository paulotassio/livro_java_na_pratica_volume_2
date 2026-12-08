/*
 * Java na prática — Volume 2
 * Capítulo 9 — Diálogos, várias janelas, tabelas e estilos
 * Gabarito — Questão 5
 * Trecho citado no texto do livro: não é um programa completo.
 */
@FXML
private void emFalta() {
    TableView<Produto> faltas = new TableView<>(estoque.getProdutos().filtered(p -> p.quantidade() == 0));
    TableColumn<Produto, String> codigo = new TableColumn<>("Código");
    codigo.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().codigo()));
    TableColumn<Produto, String> nome = new TableColumn<>("Produto");
    nome.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().nome()));
    faltas.getColumns().addAll(codigo, nome);
    faltas.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);

    Stage janela = new Stage();
    Button fechar = new Button("Fechar");
    fechar.setOnAction(e -> janela.close());
    VBox raiz = new VBox(10, faltas, fechar);
    raiz.setAlignment(Pos.CENTER_RIGHT);
    raiz.setPadding(new Insets(10));
    janela.initOwner(janela());
    janela.setTitle("Produtos em falta");
    janela.setScene(new Scene(raiz, 340, 220));
    janela.show();
}
