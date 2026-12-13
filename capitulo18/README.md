# Capítulo 18 — Projeto final: um chat com interface gráfica

Projeto do NetBeans com os programas do Capítulo 18 de *Java na prática — Volume 2*.
Abra esta pasta no NetBeans com **File → Open Project** e, na primeira vez, use **Build**
para que o Maven baixe as bibliotecas (é preciso internet).

Para executar um programa, abra o arquivo e use **Run File** (Shift+F6).

Os testes JUnit, quando houver, ficam em **Test Packages** e rodam com **Test Project** (Alt+F6).

| Arquivo ou pacote | Onde está no livro | Arquivos | Observação |
|---|---|---|---|
| `exemplo01/` | Seção 18.2 — O protocolo | ClienteChat.java, Mensagem.java, Protocolo.java, ProtocoloTest.java, ServidorChat.java, TesteDoChat.java | executar: ServidorChat, TesteDoChat |
| `trechos/Questao1Trecho01.java` | Gabarito, Questão 1 |  | fora do projeto |
| `trechos/Questao1Trecho02.java` | Gabarito, Questão 1 |  | fora do projeto |
| `trechos/Questao1Trecho03.java` | Gabarito, Questão 1 |  | fora do projeto |
| `trechos/Questao1Trecho04.java` | Gabarito, Questão 1 |  | fora do projeto |
| `trechos/Questao1Trecho05.java` | Gabarito, Questão 1 |  | fora do projeto |
| `trechos/Questao2Trecho06.java` | Gabarito, Questão 2 |  | fora do projeto |
| `trechos/Questao2Trecho07.java` | Gabarito, Questão 2 |  | fora do projeto |
| `trechos/Questao4Trecho08.java` | Gabarito, Questão 4 |  | fora do projeto |
| `trechos/Questao5Trecho09.java` | Gabarito, Questão 5 |  | fora do projeto |
| `trechos/Questao5Trecho10.java` | Gabarito, Questão 5 |  | fora do projeto |
| `questao3/` | Gabarito, Questão 3 | ChatConsole.java, ClienteChat.java, Mensagem.java, Protocolo.java | executar: ChatConsole |
| `exemplo01/` | telas do editor visual | ClienteChat.java, Mensagem.java, Protocolo.java, ProtocoloTest.java, ServidorChat.java, TelaChat.java | abrir no modo Design: TelaChat.java |

- Programas de um arquivo só ficam no pacote padrão (`src/main/java/ExemploNN.java` ou com o nome do livro).
- Programas com várias classes ficam cada um no seu pacote (`exemploNN`, `questaoK`); a linha `package`,
  omitida no livro, aparece aqui. Os arquivos FXML e CSS ficam em `src/main/resources/<pacote>/`.
- As telas do editor visual do NetBeans (JFrame Form e JDialog Form) têm dois arquivos, o `.java` e o `.form`;
  abra o `.java` no NetBeans e use o botão **Design** para ver a tela.
- `trechos/` e `erros-de-compilacao/` ficam fora do projeto de propósito.
