# Capítulo 3 — Lambdas e interfaces funcionais

Projeto do NetBeans com os programas do Capítulo 3 de *Java na prática — Volume 2*.
Abra esta pasta no NetBeans com **File → Open Project** e, na primeira vez, use **Build**
para que o Maven baixe as bibliotecas (é preciso internet).

Para executar um programa, abra o arquivo e use **Run File** (Shift+F6).

Os testes JUnit, quando houver, ficam em **Test Packages** e rodam com **Test Project** (Alt+F6).

| Arquivo ou pacote | Onde está no livro | Arquivos | Observação |
|---|---|---|---|
| `Exemplo01.java` | Seção 3.1 — Passando comportamento como parâmetro |  |  |
| `trechos/Trecho01.java` | Seção 3.1 — Passando comportamento como parâmetro |  | fora do projeto |
| `trechos/Trecho02.java` | Seção 3.1 — Passando comportamento como parâmetro |  | fora do projeto |
| `trechos/Trecho03.java` | Seção 3.2 — A sintaxe das lambdas |  | fora do projeto |
| `Exemplo02.java` | Seção 3.3 — Interfaces funcionais |  |  |
| `Exemplo03.java` | Seção 3.3 — Interfaces funcionais |  | pede dados ao usuário |
| `Exemplo04.java` | Seção 3.4 — As interfaces funcionais do Java |  |  |
| `Exemplo05.java` | Seção 3.4 — As interfaces funcionais do Java |  |  |
| `Exemplo06.java` | Seção 3.4 — As interfaces funcionais do Java |  |  |
| `Exemplo07.java` | Seção 3.5 — Lambdas nas coleções |  |  |
| `Exemplo08.java` | Seção 3.5 — Lambdas nas coleções |  |  |
| `Exemplo09.java` | Seção 3.6 — Lambdas e variáveis externas |  |  |
| `Exemplo10.java` | Seção 3.6 — Lambdas e variáveis externas |  | não compila de propósito |
| `Exemplo11.java` | Seção 3.7 — Referências a métodos |  |  |
| `Exemplo12.java` | Seção 3.8 — Resolvendo o new T() com um Supplier |  |  |
| `Exemplo13.java` | Seção 3.9 — Exemplo completo: regras de desconto |  |  |
| `trechos/Trecho04.java` | Seção Exercícios |  | fora do projeto |
| `Questao1.java` | Gabarito, Questão 1 |  |  |
| `Questao2.java` | Gabarito, Questão 2 |  |  |
| `Questao3.java` | Gabarito, Questão 3 |  | pede dados ao usuário |
| `Questao4.java` | Gabarito, Questão 4 |  |  |
| `Questao5.java` | Gabarito, Questão 5 |  |  |

- Programas de um arquivo só ficam no pacote padrão (`src/main/java/ExemploNN.java` ou com o nome do livro).
- Programas com várias classes ficam cada um no seu pacote (`exemploNN`, `questaoK`); a linha `package`,
  omitida no livro, aparece aqui. Os arquivos FXML e CSS ficam em `src/main/resources/<pacote>/`.
- `trechos/` e `erros-de-compilacao/` ficam fora do projeto de propósito.
