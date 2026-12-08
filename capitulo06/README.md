# Capítulo 6 — Testes automatizados com JUnit

Projeto do NetBeans com os programas do Capítulo 6 de *Java na prática — Volume 2*.
Abra esta pasta no NetBeans com **File → Open Project** e, na primeira vez, use **Build**
para que o Maven baixe as bibliotecas (é preciso internet).

Para executar um programa, abra o arquivo e use **Run File** (Shift+F6).

Os testes JUnit, quando houver, ficam em **Test Packages** e rodam com **Test Project** (Alt+F6).

| Arquivo ou pacote | Onde está no livro | Arquivos | Observação |
|---|---|---|---|
| `trechos/Trecho01.java` | Seção 6.5 — Asserções |  | fora do projeto |
| `trechos/Trecho02.java` | Seção 6.5 — Asserções |  | fora do projeto |
| `trechos/Trecho03.java` | Seção 6.5 — Asserções |  | fora do projeto |
| `exemplo01/` | Seção 6.3 — O primeiro teste | ContaBancaria.java, ContaBancariaTest.java |  |
| `trechos/Trecho04.java` | Seção Exercícios |  | fora do projeto |
| `exemplo02/` | Seção 6.7 — Testes parametrizados | Regras.java, RegrasTest.java |  |
| `questao1/` | Gabarito, Questão 1 | Utilitarios.java, UtilitariosTest.java |  |
| `questao2/` | Gabarito, Questão 2 | Senha.java, SenhaTest.java |  |
| `questao3/` | Gabarito, Questão 3 | Frete.java, FreteTest.java | um dos testes falha de propósito (é ele que revela o defeito do exercício) |
| `questao4/` | Gabarito, Questão 4 | Biblioteca.java, BibliotecaTest.java, Leitor.java, Livro.java, Resultado.java |  |
| `questao5/` | Gabarito, Questão 5 | Extremos.java, ExtremosTest.java, Par.java |  |

- Programas de um arquivo só ficam no pacote padrão (`src/main/java/ExemploNN.java` ou com o nome do livro).
- Programas com várias classes ficam cada um no seu pacote (`exemploNN`, `questaoK`); a linha `package`,
  omitida no livro, aparece aqui. Os arquivos FXML e CSS ficam em `src/main/resources/<pacote>/`.
- `trechos/` e `erros-de-compilacao/` ficam fora do projeto de propósito.
