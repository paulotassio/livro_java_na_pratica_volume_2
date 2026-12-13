# Capítulo 7 — Primeira janela com o editor visual

Projeto do NetBeans com os programas do Capítulo 7 de *Java na prática — Volume 2*.
Abra esta pasta no NetBeans com **File → Open Project** e, na primeira vez, use **Build**
para que o Maven baixe as bibliotecas (é preciso internet).

Para executar um programa, abra o arquivo e use **Run File** (Shift+F6).

Os testes JUnit, quando houver, ficam em **Test Packages** e rodam com **Test Project** (Alt+F6).

| Arquivo ou pacote | Onde está no livro | Arquivos | Observação |
|---|---|---|---|
| `trechos/Trecho01.java` | Seção 7.6 — Tratando o clique do botão |  | fora do projeto |
| `trechos/Trecho02.java` | Seção 7.8 — O código gerado |  | fora do projeto |
| `trechos/Trecho03.java` | Seção 7.8 — O código gerado |  | fora do projeto |
| `exemplo01/` | telas do editor visual | Saudacao.java | abrir no modo Design: Saudacao.java |
| `exemplo02/` | telas do editor visual | MediaAluno.java | abrir no modo Design: MediaAluno.java |
| `questao1/` | telas do editor visual | Temperaturas.java | abrir no modo Design: Temperaturas.java |
| `questao2/` | telas do editor visual | Calculadora.java | abrir no modo Design: Calculadora.java |
| `questao3/` | telas do editor visual | Saudacao.java | abrir no modo Design: Saudacao.java |
| `questao4/` | telas do editor visual | CalculoImc.java | abrir no modo Design: CalculoImc.java |
| `questao5/` | telas do editor visual | Contador.java | abrir no modo Design: Contador.java |

- Programas de um arquivo só ficam no pacote padrão (`src/main/java/ExemploNN.java` ou com o nome do livro).
- Programas com várias classes ficam cada um no seu pacote (`exemploNN`, `questaoK`); a linha `package`,
  omitida no livro, aparece aqui. Os arquivos FXML e CSS ficam em `src/main/resources/<pacote>/`.
- As telas do editor visual do NetBeans (JFrame Form e JDialog Form) têm dois arquivos, o `.java` e o `.form`;
  abra o `.java` no NetBeans e use o botão **Design** para ver a tela.
- `trechos/` e `erros-de-compilacao/` ficam fora do projeto de propósito.
