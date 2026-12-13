# Capítulo 14 — Threads

Projeto do NetBeans com os programas do Capítulo 14 de *Java na prática — Volume 2*.
Abra esta pasta no NetBeans com **File → Open Project** e, na primeira vez, use **Build**
para que o Maven baixe as bibliotecas (é preciso internet).

Para executar um programa, abra o arquivo e use **Run File** (Shift+F6).

Os testes JUnit, quando houver, ficam em **Test Packages** e rodam com **Test Project** (Alt+F6).

| Arquivo ou pacote | Onde está no livro | Arquivos | Observação |
|---|---|---|---|
| `Exemplo01.java` | Seção 14.1 — Processos e threads |  |  |
| `Exemplo02.java` | Seção 14.2 — Criando threads |  |  |
| `Exemplo03.java` | Seção 14.2 — Criando threads |  |  |
| `trechos/Trecho01.java` | Seção 14.2 — Criando threads |  | fora do projeto |
| `Exemplo04.java` | Seção 14.3 — Os estados de uma thread |  |  |
| `Exemplo05.java` | Seção 14.4 — Interrompendo uma thread |  |  |
| `Exemplo06.java` | Seção 14.5 — Dividindo o trabalho entre threads |  |  |
| `trechos/Trecho02.java` | Seção 14.6 — Threads virtuais |  | fora do projeto |
| `Exemplo07.java` | Seção 14.6 — Threads virtuais |  |  |
| `Questao1.java` | Gabarito, Questão 1 |  |  |
| `Questao2.java` | Gabarito, Questão 2 |  |  |
| `trechos/Questao3Trecho03.java` | Gabarito, Questão 3 |  | fora do projeto |
| `Questao4.java` | Gabarito, Questão 4 |  |  |
| `exemplo01/` | telas do editor visual | Processamento.java | abrir no modo Design: Processamento.java |
| `questao5/` | telas do editor visual | Relogio.java | abrir no modo Design: Relogio.java |

- Programas de um arquivo só ficam no pacote padrão (`src/main/java/ExemploNN.java` ou com o nome do livro).
- Programas com várias classes ficam cada um no seu pacote (`exemploNN`, `questaoK`); a linha `package`,
  omitida no livro, aparece aqui. Os arquivos FXML e CSS ficam em `src/main/resources/<pacote>/`.
- As telas do editor visual do NetBeans (JFrame Form e JDialog Form) têm dois arquivos, o `.java` e o `.form`;
  abra o `.java` no NetBeans e use o botão **Design** para ver a tela.
- `trechos/` e `erros-de-compilacao/` ficam fora do projeto de propósito.
