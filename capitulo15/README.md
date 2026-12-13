# Capítulo 15 — Sincronização e concorrência moderna

Projeto do NetBeans com os programas do Capítulo 15 de *Java na prática — Volume 2*.
Abra esta pasta no NetBeans com **File → Open Project** e, na primeira vez, use **Build**
para que o Maven baixe as bibliotecas (é preciso internet).

Para executar um programa, abra o arquivo e use **Run File** (Shift+F6).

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
| `questao1/` | Gabarito, Questão 1 | Estacionamento.java, Principal.java | executar: Principal |
| `Questao2.java` | Gabarito, Questão 2 |  |  |
| `Questao3.java` | Gabarito, Questão 3 |  |  |
| `Questao4.java` | Gabarito, Questão 4 |  |  |
| `exemplo01/` | telas do editor visual | Inicializacao.java, TelaAbertura.java, TelaPrincipal.java | abrir no modo Design: TelaAbertura.java, TelaPrincipal.java |
| `questao5/` | telas do editor visual | CopiaDeArquivo.java, TelaCopia.java | abrir no modo Design: TelaCopia.java |

- Programas de um arquivo só ficam no pacote padrão (`src/main/java/ExemploNN.java` ou com o nome do livro).
- Programas com várias classes ficam cada um no seu pacote (`exemploNN`, `questaoK`); a linha `package`,
  omitida no livro, aparece aqui. Os arquivos FXML e CSS ficam em `src/main/resources/<pacote>/`.
- As telas do editor visual do NetBeans (JFrame Form e JDialog Form) têm dois arquivos, o `.java` e o `.form`;
  abra o `.java` no NetBeans e use o botão **Design** para ver a tela.
- `trechos/` e `erros-de-compilacao/` ficam fora do projeto de propósito.
