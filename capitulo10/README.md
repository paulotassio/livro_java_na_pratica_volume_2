# Capítulo 10 — JavaFX e o Scene Builder

Projeto do NetBeans com os programas do Capítulo 10 de *Java na prática — Volume 2*.
Abra esta pasta no NetBeans com **File → Open Project** e, na primeira vez, use **Build**
para que o Maven baixe as bibliotecas (é preciso internet).

Para executar qualquer programa, abra o arquivo e use **Run File** (Shift+F6). Neste capítulo,
o Run File usa o *plugin* do JavaFX, que também executa os programas sem janela.
O **Run Project** (F6) abre a aplicação indicada em `javafx.mainClass`, no `pom.xml`: `exemplo01.App`.

Os testes JUnit, quando houver, ficam em **Test Packages** e rodam com **Test Project** (Alt+F6).

| Arquivo ou pacote | Onde está no livro | Arquivos | Observação |
|---|---|---|---|
| `exemplo01/` | Seção 10.4 — A tela no Scene Builder | App.java, Media.fxml, MediaController.java | executar: App |
| `questao1/` | Gabarito, Questão 1 | App.java, Temperaturas.fxml, TemperaturasController.java | executar: App |
| `trechos/Questao3Trecho01.java` | Gabarito, Questão 3 |  | fora do projeto |
| `questao2/` | Gabarito, Questão 2 | App.java, CalculoImc.fxml, ImcController.java | executar: App |
| `questao4/` | Gabarito, Questão 4 | App.java, Inscricao.fxml, InscricaoController.java | executar: App |

- Programas de um arquivo só ficam no pacote padrão (`src/main/java/ExemploNN.java` ou com o nome do livro).
- Programas com várias classes ficam cada um no seu pacote (`exemploNN`, `questaoK`); a linha `package`,
  omitida no livro, aparece aqui. Os arquivos FXML e CSS ficam em `src/main/resources/<pacote>/`.
- As telas do editor visual do NetBeans (JFrame Form e JDialog Form) têm dois arquivos, o `.java` e o `.form`;
  abra o `.java` no NetBeans e use o botão **Design** para ver a tela.
- `trechos/` e `erros-de-compilacao/` ficam fora do projeto de propósito.
