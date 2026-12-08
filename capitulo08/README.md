# Capítulo 8 — FXML, Scene Builder e o padrão MVC

Projeto do NetBeans com os programas do Capítulo 8 de *Java na prática — Volume 2*.
Abra esta pasta no NetBeans com **File → Open Project** e, na primeira vez, use **Build**
para que o Maven baixe as bibliotecas (é preciso internet).

Para executar qualquer programa, abra o arquivo e use **Run File** (Shift+F6). Neste capítulo,
o Run File usa o *plugin* do JavaFX, que também executa os programas sem janela.
O **Run Project** (F6) abre a aplicação indicada em `javafx.mainClass`, no `pom.xml`: `exemplo01.App`.

Os testes JUnit, quando houver, ficam em **Test Packages** e rodam com **Test Project** (Alt+F6).

| Arquivo ou pacote | Onde está no livro | Arquivos | Observação |
|---|---|---|---|
| `trechos/Trecho01.java` | Seção 8.1 — Uma tela em FXML |  | fora do projeto |
| `exemplo01/` | Seção 8.1 — Uma tela em FXML | App.java, Saudacao.fxml, SaudacaoController.java | executar: App |
| `Exemplo02.java` | Seção 8.3 — Propriedades |  |  |
| `Exemplo03.java` | Seção 8.4 — Ligações (bindings) |  |  |
| `trechos/Trecho02.java` | Seção 8.4 — Ligações (bindings) |  | fora do projeto |
| `exemplo04/` | Seção 8.5 — O padrão MVC | App.java, Boletim.java, BoletimTest.java, Media.fxml, MediaController.java | executar: App |
| `Exemplo05.java` | Seção 8.6 — Listas observáveis |  |  |
| `exemplo06/` | Seção 8.7 — Exemplo completo: agenda de contatos | Agenda.fxml, Agenda.java, AgendaController.java, App.java, Contato.java | executar: App |
| `questao1/` | Gabarito, Questão 1 | App.java, Conversor.java, ConversorTest.java, Temperaturas.fxml, TemperaturasController.java | executar: App |
| `questao2/` | Gabarito, Questão 2 | App.java | executar: App |
| `questao3/` | Gabarito, Questão 3 | App.java | executar: App |
| `questao4/` | Gabarito, Questão 4 | Agenda.fxml, Agenda.java, AgendaController.java, App.java, Contato.java | executar: App |
| `questao5/` | Gabarito, Questão 5 | Agenda.java, AgendaTest.java, Contato.java |  |

- Programas de um arquivo só ficam no pacote padrão (`src/main/java/ExemploNN.java` ou com o nome do livro).
- Programas com várias classes ficam cada um no seu pacote (`exemploNN`, `questaoK`); a linha `package`,
  omitida no livro, aparece aqui. Os arquivos FXML e CSS ficam em `src/main/resources/<pacote>/`.
- `trechos/` e `erros-de-compilacao/` ficam fora do projeto de propósito.
