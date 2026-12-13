# Capítulo 9 — Diálogos, menus, tabelas e várias janelas

Projeto do NetBeans com os programas do Capítulo 9 de *Java na prática — Volume 2*.
Abra esta pasta no NetBeans com **File → Open Project** e, na primeira vez, use **Build**
para que o Maven baixe as bibliotecas (é preciso internet).

Para executar um programa, abra o arquivo e use **Run File** (Shift+F6).

Os testes JUnit, quando houver, ficam em **Test Packages** e rodam com **Test Project** (Alt+F6).

| Arquivo ou pacote | Onde está no livro | Arquivos | Observação |
|---|---|---|---|
| `trechos/Trecho01.java` | Seção 9.3 — Tabelas: JTable |  | fora do projeto |
| `trechos/Trecho02.java` | Seção 9.4 — Várias janelas: JDialog Form |  | fora do projeto |
| `trechos/Trecho03.java` | Seção 9.4 — Várias janelas: JDialog Form |  | fora do projeto |
| `trechos/Trecho04.java` | Seção 9.5 — Abrindo e salvando arquivos: JFileChooser |  | fora do projeto |
| `exemplo01/` | telas do editor visual | Dialogos.java | abrir no modo Design: Dialogos.java |
| `exemplo02/` | telas do editor visual | DialogoProduto.java, Estoque.java, JanelaEstoque.java, Produto.java | abrir no modo Design: DialogoProduto.java, JanelaEstoque.java |
| `questao1/` | telas do editor visual | BlocoDeNotas.java | abrir no modo Design: BlocoDeNotas.java |
| `questao2/` | telas do editor visual | BlocoDeNotas.java | abrir no modo Design: BlocoDeNotas.java |
| `questao3/` | telas do editor visual | ListaDeTarefas.java | abrir no modo Design: ListaDeTarefas.java |
| `questao4/` | telas do editor visual | DialogoEmFalta.java, DialogoProduto.java, Estoque.java, JanelaEstoque.java, Produto.java | abrir no modo Design: DialogoEmFalta.java, DialogoProduto.java, JanelaEstoque.java |

- Programas de um arquivo só ficam no pacote padrão (`src/main/java/ExemploNN.java` ou com o nome do livro).
- Programas com várias classes ficam cada um no seu pacote (`exemploNN`, `questaoK`); a linha `package`,
  omitida no livro, aparece aqui. Os arquivos FXML e CSS ficam em `src/main/resources/<pacote>/`.
- As telas do editor visual do NetBeans (JFrame Form e JDialog Form) têm dois arquivos, o `.java` e o `.form`;
  abra o `.java` no NetBeans e use o botão **Design** para ver a tela.
- `trechos/` e `erros-de-compilacao/` ficam fora do projeto de propósito.
