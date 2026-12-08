# Capítulo 10 — Swing e o editor visual do NetBeans

Projeto do NetBeans com os programas do Capítulo 10 de *Java na prática — Volume 2*.
Abra esta pasta no NetBeans com **File → Open Project** e, na primeira vez, use **Build**
para que o Maven baixe as bibliotecas (é preciso internet).

Para executar um programa, abra o arquivo e use **Run File** (Shift+F6).

Os testes JUnit, quando houver, ficam em **Test Packages** e rodam com **Test Project** (Alt+F6).

| Arquivo ou pacote | Onde está no livro | Arquivos | Observação |
|---|---|---|---|
| `Exemplo01.java` | Seção 10.2 — A primeira janela |  | abre uma janela Swing |
| `Exemplo02.java` | Seção 10.3 — Componentes, layouts e eventos |  | abre uma janela Swing |
| `trechos/Trecho01.java` | Seção 10.3 — Componentes, layouts e eventos |  | fora do projeto |
| `trechos/Trecho02.java` | Seção 10.4 — Diálogos e tabelas |  | fora do projeto |
| `Exemplo03.java` | Seção 10.4 — Diálogos e tabelas |  | abre uma janela Swing |
| `trechos/Trecho03.java` | Seção 10.5 — O editor visual do NetBeans |  | fora do projeto |
| `Questao1.java` | Gabarito, Questão 1 |  | abre uma janela Swing |
| `trechos/Questao2Trecho04.java` | Gabarito, Questão 2 |  | fora do projeto |
| `Questao3.java` | Gabarito, Questão 3 |  |  |
| `questao4/` | Gabarito, Questão 4 | Principal.java, Produto.java, ProdutoTableModel.java | executar: Principal |

- Programas de um arquivo só ficam no pacote padrão (`src/main/java/ExemploNN.java` ou com o nome do livro).
- Programas com várias classes ficam cada um no seu pacote (`exemploNN`, `questaoK`); a linha `package`,
  omitida no livro, aparece aqui. Os arquivos FXML e CSS ficam em `src/main/resources/<pacote>/`.
- `trechos/` e `erros-de-compilacao/` ficam fora do projeto de propósito.
