# Capítulo 9 — Diálogos, várias janelas, tabelas e estilos

Projeto do NetBeans com os programas do Capítulo 9 de *Java na prática — Volume 2*.
Abra esta pasta no NetBeans com **File → Open Project** e, na primeira vez, use **Build**
para que o Maven baixe as bibliotecas (é preciso internet).

Para executar qualquer programa, abra o arquivo e use **Run File** (Shift+F6). Neste capítulo,
o Run File usa o *plugin* do JavaFX, que também executa os programas sem janela.
O **Run Project** (F6) abre a aplicação indicada em `javafx.mainClass`, no `pom.xml`: `exemplo01.App`.

Os testes JUnit, quando houver, ficam em **Test Packages** e rodam com **Test Project** (Alt+F6).

| Arquivo ou pacote | Onde está no livro | Arquivos | Observação |
|---|---|---|---|
| `trechos/Trecho01.java` | Seção 9.1 — Caixas de diálogo prontas: Alert |  | fora do projeto |
| `trechos/Trecho02.java` | Seção 9.1 — Caixas de diálogo prontas: Alert |  | fora do projeto |
| `trechos/Trecho03.java` | Seção 9.1 — Caixas de diálogo prontas: Alert |  | fora do projeto |
| `trechos/Trecho04.java` | Seção 9.2 — Abrindo outras janelas |  | fora do projeto |
| `trechos/Trecho05.java` | Seção 9.2 — Abrindo outras janelas |  | fora do projeto |
| `exemplo01/` | Seção 9.1 — Caixas de diálogo prontas: Alert | App.java | executar: App |
| `trechos/Trecho06.java` | Seção 9.3 — Tabelas: TableView |  | fora do projeto |
| `trechos/Trecho07.java` | Seção 9.4 — Menus |  | fora do projeto |
| `trechos/Trecho08.java` | Seção 9.5 — Estilos com CSS |  | fora do projeto |
| `exemplo02/` | Seção 9.3 — Tabelas: TableView | Aluno.java, App.java | executar: App |
| `exemplo03/` | Seção 9.6 — Exemplo completo: controle de estoque | App.java, Estoque.fxml, Estoque.java, EstoqueController.java, Produto.java, ProdutoForm.fxml, ProdutoFormController.java, estilo.css | executar: App |
| `questao1/` | Gabarito, Questão 1 | App.java | executar: App |
| `questao2/` | Gabarito, Questão 2 | App.java, Livro.java | executar: App |
| `questao3/` | Gabarito, Questão 3 | Aluno.java, App.java | executar: App |
| `trechos/Questao5Trecho09.java` | Gabarito, Questão 5 |  | fora do projeto |
| `trechos/Questao5Trecho10.java` | Gabarito, Questão 5 |  | fora do projeto |
| `questao4/` | Gabarito, Questão 4 | Agenda.fxml, Agenda.java, AgendaController.java, App.java, Contato.java, escuro.css | executar: App |

- Programas de um arquivo só ficam no pacote padrão (`src/main/java/ExemploNN.java` ou com o nome do livro).
- Programas com várias classes ficam cada um no seu pacote (`exemploNN`, `questaoK`); a linha `package`,
  omitida no livro, aparece aqui. Os arquivos FXML e CSS ficam em `src/main/resources/<pacote>/`.
- `trechos/` e `erros-de-compilacao/` ficam fora do projeto de propósito.
