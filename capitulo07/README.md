# Capítulo 7 — Primeiros passos com JavaFX

Projeto do NetBeans com os programas do Capítulo 7 de *Java na prática — Volume 2*.
Abra esta pasta no NetBeans com **File → Open Project** e, na primeira vez, use **Build**
para que o Maven baixe as bibliotecas (é preciso internet).

Para executar qualquer programa, abra o arquivo e use **Run File** (Shift+F6). Neste capítulo,
o Run File usa o *plugin* do JavaFX, que também executa os programas sem janela.
O **Run Project** (F6) abre a aplicação indicada em `javafx.mainClass`, no `pom.xml`: `exemplo01.App`.

Os testes JUnit, quando houver, ficam em **Test Packages** e rodam com **Test Project** (Alt+F6).

| Arquivo ou pacote | Onde está no livro | Arquivos | Observação |
|---|---|---|---|
| `exemplo01/` | Seção 7.3 — A primeira janela | App.java | executar: App |
| `trechos/Trecho01.java` | Seção 7.4 — Controles e eventos |  | fora do projeto |
| `exemplo02/` | Seção 7.4 — Controles e eventos | App.java | executar: App |
| `exemplo03/` | Seção 7.5 — Painéis de layout | App.java | executar: App |
| `exemplo04/` | Seção 7.5 — Painéis de layout | App.java | executar: App |
| `trechos/Trecho02.java` | Seção 7.7 — Outros tipos de evento |  | fora do projeto |
| `exemplo05/` | Seção 7.6 — Mais controles | App.java | executar: App |
| `exemplo06/` | Seção 7.7 — Outros tipos de evento | App.java | executar: App |
| `exemplo07/` | Seção 7.8 — Exemplo completo: média do aluno | App.java | executar: App |
| `questao1/` | Gabarito, Questão 1 | App.java | executar: App |
| `questao2/` | Gabarito, Questão 2 | App.java | executar: App |
| `questao3/` | Gabarito, Questão 3 | App.java | executar: App |
| `questao4/` | Gabarito, Questão 4 | App.java | executar: App |
| `questao5/` | Gabarito, Questão 5 | App.java | executar: App |

- Programas de um arquivo só ficam no pacote padrão (`src/main/java/ExemploNN.java` ou com o nome do livro).
- Programas com várias classes ficam cada um no seu pacote (`exemploNN`, `questaoK`); a linha `package`,
  omitida no livro, aparece aqui. Os arquivos FXML e CSS ficam em `src/main/resources/<pacote>/`.
- `trechos/` e `erros-de-compilacao/` ficam fora do projeto de propósito.
