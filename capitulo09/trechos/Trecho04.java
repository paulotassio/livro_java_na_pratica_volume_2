/*
 * Java na prática — Volume 2
 * Capítulo 9 — Diálogos, várias janelas, tabelas e estilos
 * Seção 9.2 — Abrindo outras janelas
 * Trecho citado no texto do livro: não é um programa completo.
 */
FXMLLoader carregador = new FXMLLoader(getClass().getResource("ProdutoForm.fxml"));
Parent raiz = carregador.load();
ProdutoFormController form = carregador.getController();
form.editar(produtoSelecionado);

Stage janela = new Stage();
janela.initOwner(palcoPrincipal);
janela.initModality(Modality.WINDOW_MODAL);
janela.setTitle("Editar produto");
janela.setScene(new Scene(raiz));
janela.showAndWait();

form.getResultado().ifPresent(produto -> estoque.substituir(produtoSelecionado, produto));
