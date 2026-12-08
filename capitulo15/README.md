# Capítulo 15 — Sincronização e concorrência moderna

Projeto do NetBeans com os programas do Capítulo 15 de *Java na prática — Volume 2*.
Abra esta pasta no NetBeans com **File → Open Project** e, na primeira vez, use **Build**
para que o Maven baixe as bibliotecas (é preciso internet).

Para executar qualquer programa, abra o arquivo e use **Run File** (Shift+F6). Neste capítulo,
o Run File usa o *plugin* do JavaFX, que também executa os programas sem janela.
O **Run Project** (F6) abre a aplicação indicada em `javafx.mainClass`, no `pom.xml`: `exemplo09.App`.

Os testes JUnit, quando houver, ficam em **Test Packages** e rodam com **Test Project** (Alt+F6).

| Arquivo ou pacote | Onde está no livro | Arquivos | Observação |
|---|---|---|---|
| `Exemplo01.java` | Seção 15.1 — Condição de corrida |  |  |
| `Exemplo02.java` | Seção 15.2 — synchronized |  |  |
| `exemplo03/` | Seção 15.2 — synchronized | Conta.java, Principal.java | executar: Principal |
| `Exemplo04.java` | Seção 15.3 — Variáveis atômicas e coleções concorrentes |  |  |
| `Exemplo05.java` | Seção 15.3 — Variáveis atômicas e coleções concorrentes |  |  |
| `Exemplo06.java` | Seção 15.3 — Variáveis atômicas e coleções concorrentes |  |  |
| `Exemplo07.java` | Seção 15.4 — Executores: pensando em tarefas |  |  |
| `Exemplo08.java` | Seção 15.5 — CompletableFuture: encadeando tarefas |  |  |
| `exemplo09/` | Seção 15.6 — A classe Task do JavaFX: uma tela de abertura | App.java, Inicializacao.java | executar: App |
| `questao1/` | Gabarito, Questão 1 | Estacionamento.java, Principal.java | executar: Principal |
| `Questao2.java` | Gabarito, Questão 2 |  |  |
| `Questao3.java` | Gabarito, Questão 3 |  |  |
| `Questao4.java` | Gabarito, Questão 4 |  |  |
| `questao5/` | Gabarito, Questão 5 | App.java, CopiaDeArquivo.java | executar: App |

- Programas de um arquivo só ficam no pacote padrão (`src/main/java/ExemploNN.java` ou com o nome do livro).
- Programas com várias classes ficam cada um no seu pacote (`exemploNN`, `questaoK`); a linha `package`,
  omitida no livro, aparece aqui. Os arquivos FXML e CSS ficam em `src/main/resources/<pacote>/`.
- `trechos/` e `erros-de-compilacao/` ficam fora do projeto de propósito.
