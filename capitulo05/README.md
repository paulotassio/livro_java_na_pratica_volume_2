# Capítulo 5 — Anotações e reflexão

Projeto do NetBeans com os programas do Capítulo 5 de *Java na prática — Volume 2*.
Abra esta pasta no NetBeans com **File → Open Project** e, na primeira vez, use **Build**
para que o Maven baixe as bibliotecas (é preciso internet).

Para executar um programa, abra o arquivo e use **Run File** (Shift+F6).

Os testes JUnit, quando houver, ficam em **Test Packages** e rodam com **Test Project** (Alt+F6).

| Arquivo ou pacote | Onde está no livro | Arquivos | Observação |
|---|---|---|---|
| `Exemplo01.java` | Seção 5.1 — O que são anotações |  | não compila de propósito |
| `Exemplo02.java` | Seção 5.1 — O que são anotações |  |  |
| `trechos/Trecho01.java` | Seção 5.2 — Criando as suas anotações |  | fora do projeto |
| `Exemplo03.java` | Seção 5.3 — Reflexão: o programa examinando a si mesmo |  |  |
| `exemplo04/` | Seção 5.4 — Lendo anotações: um validador | Aluno.java, Faixa.java, NaoVazio.java, Principal.java, Produto.java, Validador.java | executar: Principal |
| `exemplo05/` | Seção 5.5 — Chamando métodos pela reflexão: um executor de testes | Calculadora.java, Executor.java, Principal.java, Teste.java, TestesDaCalculadora.java | executar: Principal |
| `Questao1.java` | Gabarito, Questão 1 |  |  |
| `questao2/` | Gabarito, Questão 2 | Aluno.java, Principal.java, Tamanho.java, Validador.java | executar: Principal |
| `Questao3.java` | Gabarito, Questão 3 |  |  |
| `trechos/Questao4Trecho02.java` | Gabarito, Questão 4 |  | fora do projeto |
| `questao5/` | Gabarito, Questão 5 | Comando.java, Comandos.java, Principal.java | executar: Principal |

- Programas de um arquivo só ficam no pacote padrão (`src/main/java/ExemploNN.java` ou com o nome do livro).
- Programas com várias classes ficam cada um no seu pacote (`exemploNN`, `questaoK`); a linha `package`,
  omitida no livro, aparece aqui. Os arquivos FXML e CSS ficam em `src/main/resources/<pacote>/`.
- `trechos/` e `erros-de-compilacao/` ficam fora do projeto de propósito.
